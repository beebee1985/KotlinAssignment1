/**
 * Kotlin Assignment 1: Code Challenges
 * Course: Android Development (MWD3B)
 * 
 * This file contains solutions to four code challenges involving:
 * - Sum of integers
 * - Factorial calculations (iterative, lambda, and recursive)
 */

/**
 * Challenge A: Create a function that adds (sums) integers starting at 1 up to a specified maximum
 * 
 * @param max The maximum integer to sum up to (inclusive)
 * @return The sum of all integers from 1 to max
 * 
 * Example: sumIntegers(5) returns 15 (1 + 2 + 3 + 4 + 5 = 15)
 */
fun sumIntegers(max: Int): Int {
    var sum = 0
    // Iterate from 1 to max and add each number to the sum
    for (i in 1..max) {
        sum += i
    }
    return sum
}

/**
 * Challenge B: Create an iterative function that finds the factorial of a specified integer
 * 
 * @param n The integer to find the factorial of (must be non-negative)
 * @return The factorial of n (n!)
 * 
 * Example: factorialIterative(5) returns 120 (5 * 4 * 3 * 2 * 1 = 120)
 */
fun factorialIterative(n: Int): Int {
    // Handle edge case: factorial of 0 is 1
    if (n < 0) {
        throw IllegalArgumentException("Factorial is not defined for negative numbers")
    }
    
    var result = 1
    // Multiply result by each number from 1 to n
    for (i in 1..n) {
        result *= i
    }
    return result
}

/**
 * Challenge C: Rewrite the function in B using a lambda expression
 * 
 * This uses a lambda expression with the reduce function to calculate factorial.
 * 
 * @param n The integer to find the factorial of (must be non-negative)
 * @return The factorial of n (n!)
 * 
 * Example: factorialLambda(5) returns 120 (5 * 4 * 3 * 2 * 1 = 120)
 */
fun factorialLambda(n: Int): Int {
    // Handle edge case: factorial of 0 is 1
    if (n < 0) {
        throw IllegalArgumentException("Factorial is not defined for negative numbers")
    }
    
    // Use a range from 1 to n and reduce it using a lambda that multiplies values
    return (1..n).fold(1) { accumulator, value -> accumulator * value }
}

/**
 * Challenge D: Convert the function in B to a recursive function
 * 
 * @param n The integer to find the factorial of (must be non-negative)
 * @return The factorial of n (n!)
 * 
 * Example: factorialRecursive(5) returns 120 (5 * 4 * 3 * 2 * 1 = 120)
 */
fun factorialRecursive(n: Int): Int {
    // Handle edge case: factorial of 0 is 1 (base case for recursion)
    if (n < 0) {
        throw IllegalArgumentException("Factorial is not defined for negative numbers")
    }
    
    // Base case: when n is 0 or 1, return 1
    if (n <= 1) {
        return 1
    }
    
    // Recursive case: multiply n by the factorial of (n-1)
    return n * factorialRecursive(n - 1)
}

/**
 * Main function to demonstrate all four challenges
 */
fun main() {
    // Challenge A: Sum of integers
    println("=== Challenge A: Sum of Integers ===")
    val sumResult = sumIntegers(5)
    println("Sum of integers from 1 to 5: $sumResult")
    println("Expected: 15, Got: $sumResult")
    println()
    
    // Challenge B: Iterative Factorial
    println("=== Challenge B: Iterative Factorial ===")
    val iterativeResult = factorialIterative(5)
    println("Factorial of 5 (iterative): $iterativeResult")
    println("Expected: 120, Got: $iterativeResult")
    println()
    
    // Challenge C: Lambda Factorial
    println("=== Challenge C: Lambda Factorial ===")
    val lambdaResult = factorialLambda(5)
    println("Factorial of 5 (lambda): $lambdaResult")
    println("Expected: 120, Got: $lambdaResult")
    println()
    
    // Challenge D: Recursive Factorial
    println("=== Challenge D: Recursive Factorial ===")
    val recursiveResult = factorialRecursive(5)
    println("Factorial of 5 (recursive): $recursiveResult")
    println("Expected: 120, Got: $recursiveResult")
    println()
    
    // Additional test cases
    println("=== Additional Test Cases ===")
    println("Sum from 1 to 10: ${sumIntegers(10)}")
    println("Factorial of 0 (iterative): ${factorialIterative(0)}")
    println("Factorial of 0 (lambda): ${factorialLambda(0)}")
    println("Factorial of 0 (recursive): ${factorialRecursive(0)}")
    println("Factorial of 6 (all three methods):")
    println("  Iterative: ${factorialIterative(6)}")
    println("  Lambda: ${factorialLambda(6)}")
    println("  Recursive: ${factorialRecursive(6)}")
}
