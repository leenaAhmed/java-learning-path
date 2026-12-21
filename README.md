# Java Learning Journey

My notes and practice code while learning Java, one topic at a time.

## Topics

| # | Topic | Folder | What's inside |
|---|-------|--------|---------------|
| 1 | Basics | [`src/basics`](src/basics) | Primitive vs. reference types, `Scanner` input, `if/else`, `Random`, `Math` methods |
| 2 | OOP | [`src/oop/employee`](src/oop/employee) | Classes, constructors, encapsulation, `static`, inheritance (`Manager extends Employee`), overriding, overloading, `enum` |
| 3 | Mini project | [`src/projects`](src/projects) | Mortgage calculator with input validation and currency formatting |

## How to run

Requires JDK 25+ (uses `IO.print` / `IO.println`).

```bash
javac -d out $(find src -name "*.java")
java -cp out basics.BasicsDemo
java -cp out oop.employee.Main
java -cp out projects.MortgageCalculator
```

Or open the folder in IntelliJ IDEA and run any class that has a `main` method.
