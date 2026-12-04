# code-blocks
A code blocks thing.

## How to use

Go to the releases section and select a version. You will see a `codeblocks-<version-name>.jar` file.
Download this, navigate to the directory you downloaded it from, and run the command
```shell
mvn install
```

To add it to a Maven project, add this to the `dependencies` section of your `pom.xml` file:
```xml
<dependency>
  <groupId>org.lostguard</groupId>
  <artifactId>codeblocks</artifactId>
  <version>${codeblocks-version}</version>
</dependency>
```

To add it to a Gradle project, add this to the `dependencies` section of your `build.gradle` file:
```build.gradle
'org.lostguard:codeblocks:<version-number>'
```
