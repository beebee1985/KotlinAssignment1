# Kotlin Assignment 1

**Course Code:** MWD3B (Android)  
**Course Name:** Android Development  
**Assignment:** Assignment 1

## Overview

This project contains solutions to four Kotlin code challenges focusing on fundamental language concepts including functions, lambdas, and recursion.

## Project Structure

```
KotlinAssignment1/
├── src/
│   └── main/
│       └── kotlin/
│           └── Challenges.kt
├── build.gradle.kts
├── settings.gradle.kts
└── README.md
```

## Challenges

### Challenge A: Sum of Integers
Function `sumIntegers(max: Int)` - Adds integers starting at 1 up to a specified maximum.
- **Example:** `sumIntegers(5)` returns `15` (1 + 2 + 3 + 4 + 5)

### Challenge B: Iterative Factorial
Function `factorialIterative(n: Int)` - Finds the factorial of a specified integer using iteration.
- **Example:** `factorialIterative(5)` returns `120` (5 × 4 × 3 × 2 × 1)

### Challenge C: Lambda Factorial
Function `factorialLambda(n: Int)` - Rewritten factorial function using lambda expressions with `fold`.
- **Example:** `factorialLambda(5)` returns `120`

### Challenge D: Recursive Factorial
Function `factorialRecursive(n: Int)` - Factorial function implemented recursively.
- **Example:** `factorialRecursive(5)` returns `120`

## Running the Project

To run the project from the command line:

```bash
./gradlew run
```

## Implementation Details

All functions include:
- Appropriate error handling (e.g., negative number validation for factorials)
- Comprehensive inline documentation
- Example usage in the `main()` function
- Edge case handling (e.g., factorial of 0 = 1)

## Technologies Used

- **Language:** Kotlin
- **Build Tool:** Gradle
- **JVM Target:** 11

## References

- Wenderlich, R. (2021). Kotlin Apprentice. Kodeco.
- Kotlin Official Documentation: https://kotlinlang.org/docs/
