# my-notes

Multi-module Gradle project (Kotlin DSL) for interview-prep notes and hands-on Java practice
covering high-level design (HLD), low-level design (LLD), and programming language fundamentals.

## Prerequisites

- **JDK 21** – the build uses a Java toolchain; if JDK 21 is not installed, the
  [foojay-resolver](https://github.com/gradle/foojay-toolchains) plugin downloads it automatically.
- **Gradle** – not required locally. Use the included wrapper (`./gradlew`, Gradle 9.5.1).

## Project structure

```
my-notes/
├── app/                              # notes (Markdown) + sample Java CLI
│   ├── build.gradle.kts
│   └── src/main/java/org/example/
│       ├── domain_1_high_level_design/         # HLD notes
│       ├── domain_2_low_level_design/          # LLD notes
│       └── domain_3_programming_language/   
│           └── module_1_java/                  # Java notes
│               ├── _01_textbook_Y_Daniel_Liang_12Ed/
│               └── _02_textbook_Y_Daniel_Liang_12Ed/
├── lld-design-patterns/                        # runnable design-pattern implementations
│   ├── build.gradle.kts
│   └── src/main/java/org/example/
│       └── <category>/<pattern>/               # each pattern has its own package + README
├── lld-jira/                                   # Jira-like LLD exercise (spec-driven via OpenSpec)
│   ├── build.gradle.kts
│   ├── .github/                                # OpenSpec prompts and skills
│   ├── openspec/                               # OpenSpec config, specs, and changes
│   └── src/{main,test}/java/org/example/lldjira/
├── lld-meeting-room-scheduling-system/         # Meeting room scheduling LLD exercise
│   ├── build.gradle.kts
│   └── src/{main,test}/java/org/example/
├── lld-flipkart-minutes/                       # Quick-commerce (Flipkart Minutes) LLD exercise
│   ├── build.gradle.kts
│   └── src/{main,test}/java/org/example/
├── gradle/
│   ├── libs.versions.toml                      # shared dependency version catalog
│   └── wrapper/
├── gradle.properties                 # Gradle settings (configuration cache enabled)
└── settings.gradle.kts               # root project name + included modules
```

## Modules

| Module                               | Main class                                   | Description                                                                  |
|--------------------------------------|----------------------------------------------|------------------------------------------------------------------------------|
| `app`                                | `org.example.App`                            | Markdown notes for HLD & LLD, plus a sample CLI (uses Guava)                 |
| `lld-design-patterns`                | `org.example.LldDesignPatterns`              | Runnable examples of design patterns, one package + README per pattern       |
| `lld-jira`                           | `org.example.lldjira.LldJira`                | Jira-like system LLD exercise; changes are proposed and tracked via OpenSpec |
| `lld-meeting-room-scheduling-system` | `org.example.LldMeetingRoomSchedulingSystem` | Meeting room scheduling system LLD exercise                                  |
| `lld-flipkart-minutes`               | `org.example.LldFlipkartMinutes`             | Quick-commerce order placement and delivery-partner dispatch LLD exercise    |

## Notes

Notes live as Markdown under `app/src/main/java/org/example/` and are organised as
`domain_N_<name>/module_N_<name>/_NN_<topic>.md` (sub-topics use `_NN~MM_<subtopic>.md`).

## Domain 3: programming language

### Module 1: Java

#### documentations

- Java 17 - https://docs.oracle.com/en/java/javase/17/docs/api/
- Java 21 - https://docs.oracle.com/en/java/javase/21/docs/api/
- Java 25 - https://docs.oracle.com/en/java/javase/25/docs/api/
- online eBook - https://javabook.mccue.dev/
- quick summary - https://dev.java/learn/
- history of Java (technical) - https://javaalmanac.io/
- quick reference - https://www.javatpoint.com/java-tutorial
- quick reference - https://www.w3schools.com/java/

##### java modules and packages

- [java.base](https://docs.oracle.com/en/java/javase/17/docs/api/java.base/module-summary.html)
    - [java.lang](https://docs.oracle.com/en/java/javase/17/docs/api/java.base/java/lang/package-summary.html)
    - [java.util](https://docs.oracle.com/en/java/javase/17/docs/api/java.base/java/util/package-summary.html)
        - [java.util.concurrent](https://docs.oracle.com/en/java/javase/17/docs/api/java.base/java/util/concurrent/package-summary.html)
        - [java.util.stream](https://docs.oracle.com/en/java/javase/17/docs/api/java.base/java/util/stream/package-summary.html)
        - [java.util.function](https://docs.oracle.com/en/java/javase/17/docs/api/java.base/java/util/function/package-summary.html)
    - [java.net](https://docs.oracle.com/en/java/javase/17/docs/api/java.base/java/net/package-summary.html)
        - [java.net.http](https://docs.oracle.com/en/java/javase/17/docs/api/java.net.http/java/net/http/package-summary.html)

#### basic practice problems

- https://www3.ntu.edu.sg/home/ehchua/programming/java/J2a_BasicsExercises.html
    - https://www3.ntu.edu.sg/home/ehchua/programming/java/J1a_Introduction.html
    - https://www3.ntu.edu.sg/home/ehchua/programming/java/DataRepresentation.html#NumberSystems
- https://codingbat.com/java

#### string, array, collections, map, streams

- part_1: string
    - [CharSequence Interface](app/src/main/java/org/example/domain_3_programming_language/module_1_java/_01_string/CharSequenceInterface.md)
    - [String Class](app/src/main/java/org/example/domain_3_programming_language/module_1_java/_01_string/String.md)
    - [StringBuilder Class](app/src/main/java/org/example/domain_3_programming_language/module_1_java/_01_string/StringBuilder.md)
- part_2: array
    - [Arrays Class](app/src/main/java/org/example/domain_3_programming_language/module_1_java/_02_array/Arrays.md)
- part_3: collection
    - [Collection Interface](app/src/main/java/org/example/domain_3_programming_language/module_1_java/_03_collection/CollectionInterface.md)
    - [Collections Class](app/src/main/java/org/example/domain_3_programming_language/module_1_java/_03_collection/Collections.md)
    - [Comparable Interface](app/src/main/java/org/example/domain_3_programming_language/module_1_java/_03_collection/ComparableInterface.md)
    - [Comparator Interface](app/src/main/java/org/example/domain_3_programming_language/module_1_java/_03_collection/ComparatorInterface.md)
    - [Iterable Interface](app/src/main/java/org/example/domain_3_programming_language/module_1_java/_03_collection/IterableInterface.md)
    - [Iterator Interface](app/src/main/java/org/example/domain_3_programming_language/module_1_java/_03_collection/IteratorInterface.md)
- part_4: list
    - [List Interface](app/src/main/java/org/example/domain_3_programming_language/module_1_java/_04_list/ListInterface.md)
    - [List Iterator Interface](app/src/main/java/org/example/domain_3_programming_language/module_1_java/_04_list/ListIteratorInterface.md)
- part_5: set
    - [Set Interface](app/src/main/java/org/example/domain_3_programming_language/module_1_java/_05_set/SetInterface.md)
    - [SortedSet Interface](app/src/main/java/org/example/domain_3_programming_language/module_1_java/_05_set/SortedSetInterface.md)
    - [NavigableSet Interface](app/src/main/java/org/example/domain_3_programming_language/module_1_java/_05_set/NavigableSetInterface.md)
- part_6: queue deque
    - [Queue & Deque Interface](app/src/main/java/org/example/domain_3_programming_language/module_1_java/_06_queue_deque/QueueDequeInterface.md)
- part_7: map
    - [Map Interface](app/src/main/java/org/example/domain_3_programming_language/module_1_java/_07_map/MapInterface.md)
    - [Map.Entry Interface](app/src/main/java/org/example/domain_3_programming_language/module_1_java/_07_map/Map.EntryInterface.md)
    - [SortedMap Interface](app/src/main/java/org/example/domain_3_programming_language/module_1_java/_07_map/SortedMapInterface.md)
    - [NavigableMap Interface](app/src/main/java/org/example/domain_3_programming_language/module_1_java/_07_map/NavigableMapInterface.md)
- part_8: streams
    - [BaseStream Interface](app/src/main/java/org/example/domain_3_programming_language/module_1_java/_08_streams/BaseStreamInterface.md)
    - [Stream Interface](app/src/main/java/org/example/domain_3_programming_language/module_1_java/_08_streams/StreamInterface.md)
    - [Collector Interface](app/src/main/java/org/example/domain_3_programming_language/module_1_java/_08_streams/CollectorInterface.md)
    - [Collectors Class](app/src/main/java/org/example/domain_3_programming_language/module_1_java/_08_streams/Collectors.md)

#### textbook - Herbert Schildt, 12Ed

Java, The Complete reference 12Ed - Herbert Schildt

- https://www.accessengineeringlibrary.com/content/book/9781260463415
- https://github.com/sudouser777/Java-The-Complete-Reference-12th-Edition-Source-Code

| Chapter | Title                     |  Read   |  Notes  | Revision Dates |
|:-------:|:--------------------------|:-------:|:-------:|:--------------:|
| **11**  | Multithreaded Programming | &check; |         |                |
| **14**  | Generics                  | &check; | &check; |                |
| **15**  | Lambda Expressions        |         |         |                |
| **29**  | The Concurrency Utilities | &check; |         |                |
| **30**  | The Stream API            |         |         |                |

### textbook - Y. Daniel Liang, 12Ed

Introduction to Java Programming, Comprehensive, 12/E - Y. Daniel Liang

- https://media.pearsoncmg.com/bc/abp/cs-resources/products/product.html#product,isbn=0136519350
- https://media.pearsoncmg.com/ph/esm/ecs_liang_ijp_12/cw/ (companion website)
- https://media.pearsoncmg.com/ph/esm/ecs_liang_ijp_12/cw/content/ExampleByChapters.html (examples by chapter)
- https://media.pearsoncmg.com/ph/esm/ecs_liang_ijp_12/cw/#checkpoints (checkpoint questions)
- https://media.pearsoncmg.com/ph/esm/ecs_liang_ijp_12/cw/#selftest (self test questions)

| Chapter | Title                                       |  Read   |  Notes  | Revision Dates |
|:-------:|:--------------------------------------------|:-------:|:-------:|:--------------:|
| **19**  | Generics                                    |         |         |                |
| **30**  | Aggregate Operations for Collection Streams | &check; | &check; |                |
| **32**  | Multithreading and Parallel Programming     | &check; |         |                |

## Build & run

```sh
./gradlew build
./gradlew :app:run
./gradlew :lld-design-patterns:run
./gradlew :lld-jira:run
./gradlew :lld-meeting-room-scheduling-system:run
./gradlew :lld-flipkart-minutes:run
```

> **Note:** when copy-pasting a command that has a trailing `# comment` into an interactive
> zsh shell, drop the comment (or `setopt INTERACTIVE_COMMENTS`), otherwise zsh passes `#`
> to Gradle as a task name.

## Testing

```sh
./gradlew test               # run tests in all modules
./gradlew :lld-jira:test     # run tests for a single module
./gradlew :lld-meeting-room-scheduling-system:test
./gradlew :lld-flipkart-minutes:test
```

HTML reports are written to `<module>/build/reports/tests/test/index.html`.

## Dependency management

Dependency versions are centralised in `gradle/libs.versions.toml`. To add a library:

1. Add a version under `[versions]` and an entry under `[libraries]`:

   ```toml
   [versions]
   gson = "2.11.0"

   [libraries]
   gson = { module = "com.google.code.gson:gson", version.ref = "gson" }
   ```

2. Reference it from any module's `build.gradle.kts`:

   ```kotlin
   dependencies {
       implementation(libs.gson)
   }
   ```

## Adding a new module

1. Create the module directory with a `build.gradle.kts` (copy `lld-jira/build.gradle.kts` as a starting point).
2. Add sources under `<module>/src/main/java` and tests under `<module>/src/test/java`.
3. Register the module in `settings.gradle.kts`:

   ```kotlin
   include("my-new-module")
   ```

4. Verify with `./gradlew :my-new-module:build`.

## Useful Gradle commands

```sh
./gradlew projects                 # list all modules
./gradlew tasks                    # list available tasks
./gradlew clean                    # remove build outputs
./gradlew :app:installDist         # create a runnable distribution in app/build/install/app
./gradlew :app:distZip             # package the app as a zip
```

## Configuration notes

- The [configuration cache](https://docs.gradle.org/current/userguide/configuration_cache.html) is
  enabled in `gradle.properties` for faster builds. If you hit build-script issues, retry with
  `--no-configuration-cache` to rule it out.

## IDE setup

Open the root folder in IntelliJ IDEA or VS Code (with the Gradle extension). The Gradle import
picks up all included modules automatically; no per-module setup is required.
