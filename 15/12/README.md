# 12 - Maven: a `pacman` projekt

A **Maven** egy build eszköz. A projektet egyetlen fájlban, a `pom.xml`-ben
írjuk le (mi a neve, melyik Java verziót használja, milyen könyvtárakra
van szüksége), a Maven pedig:

- letölti a könyvtárakat (és azokat is, amikre *azoknak* van szükségük),
- lefordítja a kódot, lefuttatja a teszteket és elkészíti a `.jar` fájlt,
- mindezt ugyanúgy csinálja parancssorból, IntelliJ-ből vagy egy CI
  szerverről.

## 1. Ellenőrzés

```
java -version
mvn -v
```

Ha nincs `mvn`: [maven.apache.org/download.cgi](https://maven.apache.org/download.cgi),
a zip kicsomagolása, a `bin` mappa hozzáadása a `PATH`-hoz, új terminál.

## 2. Projekt létrehozása

A `15/12` mappából:

```
mvn archetype:generate "-DarchetypeGroupId=org.apache.maven.archetypes" "-DarchetypeArtifactId=maven-archetype-quickstart" "-DarchetypeVersion=1.5" "-DgroupId=progtech" "-DartifactId=pacman" "-Dpackage=pacman" "-Dversion=1.0-SNAPSHOT" "-DjavaCompilerVersion=21" "-DinteractiveMode=false"
```

- `maven-archetype-quickstart`: a projektsablon (archetípus)
- `groupId:artifactId:version`: a projekt koordinátái
- `package`: a Java csomag
- `javaCompilerVersion`: a Java verzió
- az idézőjelek PowerShell miatt kellenek
- `-D` paraméterek nélkül egyenként rákérdez az értékekre
- a letöltött fájlok helye: `~/.m2/repository`

IntelliJ-ben: *File > New > Project... > Maven Archetype*.

## 3. Szerkezet

```
pacman/
├── pom.xml                         a projekt leírása, függőségek
└── src/
    ├── main/java/pacman/App.java   kód
    └── test/java/pacman/AppTest.java  tesztek
```

## 4. Buildelés

```
cd pacman
mvn compile          fordítás -> target/classes
mvn test             fordítás + tesztek
mvn package          fordítás + tesztek + target/pacman-1.0-SNAPSHOT.jar
mvn install          a jar bemásolása a ~/.m2-be
mvn clean            a target/ törlése
mvn clean package    buildelés nulláról
```

Életciklus: `validate -> compile -> test -> package -> verify -> install`.
Egy fázis az összes előtte lévőt is lefuttatja. A `target/` mappát nem
commitoljuk.

## 5. SQLite függőség

A `pom.xml` `<dependencies>` részébe (a koordináták a
[mvnrepository.com](https://mvnrepository.com) oldalon kereshetők):

```xml
<dependency>
  <groupId>org.xerial</groupId>
  <artifactId>sqlite-jdbc</artifactId>
  <version>3.53.4.0</version>
</dependency>
```

```
mvn dependency:tree    az összes függőség listája
```

## 6. Futtatás

A `pom.xml`-be, a `<build>` részen belül, de a `<pluginManagement>`
részen kívül:

```xml
<plugins>
  <plugin>
    <groupId>org.codehaus.mojo</groupId>
    <artifactId>exec-maven-plugin</artifactId>
    <version>3.5.0</version>
    <configuration>
      <mainClass>pacman.App</mainClass>
    </configuration>
  </plugin>
</plugins>
```

```
mvn compile exec:java
```
