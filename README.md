# Assignment 1 – Random Number Generator Statistics

This program generates random numbers in the range [0, 1) using three different Java random number generators and analyzes the results using descriptive statistics.

## Random Number Generators
- java.util.Random  
- Math.random()  
- java.util.concurrent.ThreadLocalRandom  

## Sample Sizes
The program tests the following sample sizes:
- n = 10
- n = 50
- n = 100

For each sample size, all three generators are used, producing 9 total results.

## Statistics Calculated
- Number of elements (n)
- Mean
- Sample standard deviation
- Minimum
- Maximum

As the sample size increases, the mean approaches 0.5 and the standard deviation approaches approximately 0.29.