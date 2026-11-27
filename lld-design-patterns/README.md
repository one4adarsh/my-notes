# lld-design-patterns

`lld-design-patterns` contains a package per pattern with a `Main` class and a `README.md`
explaining the roles and thought process:

| Category    | Pattern        | Package                |
|-------------|----------------|------------------------|
| Creational  | Factory Method | `creational.factory`   |
| Structural  | Decorator      | `structural.decorator` |
| Behavioural | Strategy       | `behavioural.strategy` |
| Behavioural | Observer       | `behavioural.observer` |

Run a specific demo by passing its main class:

```sh
./gradlew :lld-design-patterns:run -PmainClass=org.example.behavioural.strategy.Main
```

Without `-PmainClass` the module's default entry point (`org.example.LldDesignPatterns`) runs.

## Adding a new design pattern example

1. Create a package under `lld-design-patterns/src/main/java/org/example/<category>/<pattern>/`
   (categories: `creational`, `structural`, `behavioural`).
2. Add the pattern classes, a `Main` class demonstrating usage, and a `README.md` describing the
   roles, steps, and example (see `behavioural/strategy/README.md`).
3. Run it with `./gradlew :lld-design-patterns:run -PmainClass=org.example.<category>.<pattern>.Main`.