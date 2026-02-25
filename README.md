# Report System Detective (JavaBasics_Task_182_V0.1)

## 📖 Description
This project demonstrates how to trace an error through multiple layers of method calls. By creating a chain of methods (`main` -> `calculateReportData` -> `processRawNumbers`), we simulate a complex system where a low-level mathematical error causes the entire application to crash. The focus is on reading the Stack Trace to understand the path the program took before the failure.

## 📋 Requirements Compliance
- **Task**: Create three methods: `main`, `calculateReportData`, and `processRawNumbers`.
- **Chain**: `main` calls `calculateReportData`, which calls `processRawNumbers`.
- **Error**: Provoke a division by zero in the final method (`processRawNumbers`).
- **Goal**: Analyze the Stack Trace to see the complete call sequence.

## 🚀 Architectural Stack
- Java 8+

## 🏗️ Implementation Details
When an exception occurs in `processRawNumbers`, Java records every method currently active in the call stack. The resulting Stack Trace lists these methods in reverse order: from the point of failure back to the entry point (`main`). This "unwinding" of the stack is the primary tool for debugging complex software.

## 📋 Expected result
```text
Exception in thread "main" java.lang.ArithmeticException: / by zero
	at com.yurii.pavlenko.Solution.processRawNumbers(Solution.java:28)
	at com.yurii.pavlenko.Solution.calculateReportData(Solution.java:18)
	at com.yurii.pavlenko.Solution.main(Solution.java:10)

Process finished with exit code 1
```

## 💻 Code Example

Project Structure:

    src/com/yurii/pavlenko/
                    └── Solution.java

Code
```java
package com.yurii.pavlenko;

public class Solution {

    public static void main(String[] args) {
        calculateReportData();
    }

    public static void calculateReportData() {
        processRawNumbers();
    }

    public static void processRawNumbers() {

        int baseValue = 100;
        int divisor = 0;
        int result = baseValue / divisor;

        System.out.println("Processing result: " + result);
    }
}
```

## ⚖️ License
This project is licensed under the **MIT License**.

Copyright (c) 2026 Yurii Pavlenko

Permission is hereby granted, free of charge, to any person obtaining a copy of this software and associated documentation files...

License: [MIT](LICENSE)
