# MyBatis Navigation Plugin

A simple and efficient IntelliJ IDEA plugin that provides navigation between Java MyBatis Mapper interfaces and their corresponding XML Mapper files.

## Features

- **Java to XML Navigation**: Quickly navigate from a method in a Java Mapper interface to its corresponding SQL definition in the MyBatis XML file.
  - Detects MyBatis Mapper interfaces automatically.
  - Adds a navigation icon (arrow) in the gutter next to the method.
  - Supports standard MyBatis XML tags: `<select>`, `<insert>`, `<update>`, `<delete>`.

## Installation

### From Source
1. Clone this repository.
2. Open the project in IntelliJ IDEA.
3. Run the `./gradlew buildPlugin` task.
4. The plugin file will be generated in `build/libs/mybatis-navigation-plugin-1.0-SNAPSHOT.jar`.
5. In IntelliJ IDEA, go to **Settings/Preferences** > **Plugins** > **Gear Icon** > **Install Plugin from Disk...** and select the generated JAR file.

## Usage

1. Open a Java project that uses MyBatis.
2. Open a Mapper interface file.
3. If a corresponding XML file exists (matching namespace and method name), you will see a navigation arrow in the left gutter.
4. Click the arrow to jump directly to the SQL definition in the XML file.

## Development

### Prerequisites
- JDK 17
- IntelliJ IDEA Community or Ultimate

### Build
```bash
./gradlew build
```

### Run
```bash
./gradlew runIde
```

## License

This project is licensed under the MIT License - see the [LICENSE](LICENSE) file for details.
