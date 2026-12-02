# Advent of Code 2026 – Day 1

My solution to Advent of Code 2026, Day 1, implemented in Java.

## Requirements

- Java 25 or newer
- GNU Make (optional)

## Tested environment

- OpenJDK 25.0.5.1 (Eclipse Temurin)
- Windows 11

## Usage

Run with the original input:

```bash
make run
```

Run with sample data:

```bash
make sample
```

Generate random test data and run both solutions:

```bash
make generate_test
```

Alternatively, run directly without Make:

```bash
java Main.java data/input.txt
```

## Implementation

- `firstSolution()` – finds the three most frequent numbers and calculates their product.
- `secondSolution()` – finds the three least frequent numbers and calculates their product.
- `oldFirstSolution()` – initial implementation, kept for comparison.

## Test data

`TestDataGenerator.java` generates 2000 random integers between 200 and 500 and saves them to `data/test_input.txt`, one number per line.

The `data/` directory must exist before running the program.

## Complexity

Both current solutions have:

- Time complexity: O(n) on average
- Space complexity: O(k), where k is the number of unique integers.

## Puzzle input

Original puzzle inputs are not included in this repository.

[Advent of Code 2026 – Day 1](https://adventofcode.com/2026/day/1)