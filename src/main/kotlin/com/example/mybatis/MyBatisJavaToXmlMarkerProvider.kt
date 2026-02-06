package com.example.mybatis

import com.intellij.codeInsight.daemon.RelatedItemLineMarkerInfo
import com.intellij.codeInsight.daemon.RelatedItemLineMarkerProvider
import com.intellij.codeInsight.navigation.NavigationGutterIconBuilder
import com.intellij.icons.AllIcons
import com.intellij.openapi.project.Project
import com.intellij.psi.PsiElement
import com.intellij.psi.PsiManager
import com.intellij.psi.PsiMethod
import com.intellij.psi.search.GlobalSearchScope
import com.intellij.psi.search.PsiSearchHelper
import com.intellij.psi.util.PsiTreeUtil
import com.intellij.psi.xml.XmlFile
import com.intellij.psi.xml.XmlTag

/**
 * Provides navigation markers from Java Mapper interface methods to their corresponding
 * MyBatis XML SQL definitions.
 */
class MyBatisJavaToXmlMarkerProvider : RelatedItemLineMarkerProvider() {

    override fun collectNavigationMarkers(
        element: PsiElement,
        result: MutableCollection<in RelatedItemLineMarkerInfo<*>>
    ) {
        // 1. Intercept PsiMethod types only.
        // We only care about methods in interfaces (Mapper interfaces).
        if (element !is PsiMethod) return
        
        // Ensure the containing class is an interface (MyBatis Mappers are interfaces).
        val containingClass = element.containingClass ?: return
        if (!containingClass.isInterface) return

        // 2. Get the fully qualified name of the interface (acts as the XML namespace).
        val interfaceQualifiedName = containingClass.qualifiedName ?: return

        // 3. Get the method name (acts as the XML statement id).
        val methodName = element.name
        if (methodName.isEmpty()) return

        val project = element.project
        val scope = GlobalSearchScope.allScope(project)
        val targets = mutableListOf<XmlTag>()

        // 4. Use PsiSearchHelper to efficiently search for XML files containing the namespace.
        // This is much more performant than iterating over all XML files in the project.
        // We search for the interface qualified name string in the project scope.
        PsiSearchHelper.getInstance(project).processAllFilesWithWord(
            interfaceQualifiedName,
            scope,
            { virtualFile ->
                // Filter by file extension to ensure we only check XML files.
                if (virtualFile.extension == "xml") {
                    val psiFile = PsiManager.getInstance(project).findFile(virtualFile)
                    if (psiFile is XmlFile) {
                        // 5. Parse XML and verify the namespace and id match.
                        val rootTag = psiFile.rootTag
                        if (rootTag != null && rootTag.name == "mapper") {
                            val namespace = rootTag.getAttributeValue("namespace")
                            // Check if the namespace matches the interface qualified name.
                            if (interfaceQualifiedName == namespace) {
                                // Find the sub-tag with the matching id (method name).
                                findMatchingTag(rootTag, methodName)?.let { tag ->
                                    targets.add(tag)
                                }
                            }
                        }
                    }
                }
                true // Continue processing other files
            },
            true // Case sensitive search
        )

        // Output: If targets are found, create the navigation marker.
        if (targets.isNotEmpty()) {
            val builder = NavigationGutterIconBuilder.create(AllIcons.General.ArrowRight)
                .setTargets(targets)
                .setTooltipText("Navigate to MyBatis XML")
            
            result.add(builder.createLineMarkerInfo(element.nameIdentifier ?: element))
        }
    }

    /**
     * Helper method to find a sub-tag with the specific 'id' attribute in the mapper XML.
     * Supported tags: select, insert, update, delete.
     */
    private fun findMatchingTag(rootTag: XmlTag, methodName: String): XmlTag? {
        val targetTags = setOf("select", "insert", "update", "delete")
        
        for (subTag in rootTag.subTags) {
            if (subTag.name in targetTags) {
                val id = subTag.getAttributeValue("id")
                if (id == methodName) {
                    return subTag
                }
            }
        }
        return null
    }
}
