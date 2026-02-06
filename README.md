# MyBatis Navigation Plugin

一个简单高效的 IntelliJ IDEA 插件，实现 Java MyBatis Mapper 接口与 XML 配置文件之间的快速跳转。

##  功能特性

- **Java 跳转到 XML**：自动检测 Mapper 接口，在方法旁显示导航图标，点击即可跳转到对应的 XML SQL 定义。
- **智能匹配**：支持 `<select>`, `<insert>`, `<update>`, `<delete>` 标签的精准定位。

## 安装与使用

1. **源码安装**：
   ```bash
   ./gradlew buildPlugin
   ```
   在 IDEA 中选择 `Install Plugin from Disk...`，安装 `build/libs` 下生成的 jar 包。

2. **使用方法**：
   打开包含 MyBatis Mapper 的项目，点击接口方法左侧的箭头图标即可跳转。


##  开源协议

基于 [MIT License](LICENSE) 开源。
