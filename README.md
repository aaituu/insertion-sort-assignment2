# Assignment 2: Insertion Sort Implementation

**Student A - Pair 1: Basic Quadratic Sorts**

## Algorithm Overview

Insertion Sort is a simple comparison-based sorting algorithm that builds the final sorted array one item at a time. It is efficient for small datasets and nearly-sorted data.

### Complexity Analysis

#### Time Complexity
- **Best Case: Θ(n)** - When array is already sorted
- **Average Case: Θ(n²)** - Random data
- **Worst Case: Θ(n²)** - Reverse sorted array

#### Space Complexity
- **Θ(1)** - In-place sorting, uses only constant extra space

## Project Structure

```
insertion-sort/
├── src/
│   ├── main/java/
│   │   ├── algorithms/InsertionSort.java      # Main implementation
│   │   ├── metrics/PerformanceTracker.java    # Metrics collection
│   │   └── cli/BenchmarkRunner.java           # CLI benchmarking tool
│   └── test/java/
│       └── algorithms/InsertionSortTest.java  # Comprehensive tests
├── docs/
│   ├── analysis-report.pdf                    # Detailed analysis
│   └── performance-plots/                     # Graphs and visualizations
├── benchmarks/results/                        # CSV benchmark data
├── pom.xml                                    # Maven configuration
└── README.md
```

## Features

### Optimizations Implemented

1. **Early Exit for Sorted Data**
   - Checks if array is already sorted in O(n) time
   - Avoids unnecessary comparisons

2. **Binary Search Insertion**
   - Uses binary search to find insertion position
   - Reduces comparisons from O(n) to O(log n) per element
   - Note: Still O(n²) due to element shifting

3. **Nearly-Sorted Optimization**
   - Skips elements already in correct position
   - Excellent performance on almost-sorted data

## Building and Running

### Prerequisites
- Java 17 or higher
- Maven 3.6+

### Build Project
```bash
mvn clean compile
```

### Run Tests
```bash
mvn test
```

### Run Benchmarks
```bash
mvn package
java -jar target/insertion-sort-1.0.0.jar
```

Or with Maven:
```bash
mvn exec:java -Dexec.mainClass="cli.BenchmarkRunner"
```

## Usage Example

```java
import algorithms.InsertionSort;

int[] arr = {5, 2, 8, 1, 9};
InsertionSort sorter = new InsertionSort();
sorter.sort(arr);
// arr is now [1, 2, 5, 8, 9]
```

## Testing

Comprehensive test suite covers:
- Edge cases (empty, single element)
- Already sorted arrays
- Reverse sorted arrays
- Duplicate elements
- Negative numbers
- Large random datasets
- Comparison with Java's built-in sort

## Performance Results

Results will be generated in `benchmarks/results/insertion_sort_results.csv`

Expected complexity behavior:
- **Best case (sorted):** ~O(n) comparisons
- **Worst case (reverse):** ~O(n²) comparisons
- **Average case:** ~O(n²) comparisons

## Implementation Details

### Key Operations Tracked
- **Comparisons:** Element comparisons during sorting
- **Swaps:** Element movements/assignments
- **Array Accesses:** Read/write operations
- **Execution Time:** Nanosecond precision timing

## Git Workflow

This project follows semantic commits:
- `feat`: New features
- `fix`: Bug fixes
- `test`: Test additions
- `docs`: Documentation
- `perf`: Performance improvements
- `refactor`: Code refactoring

## Author

**Student A** - Pair 1 (Basic Quadratic Sorts)

## License

Educational project for Algorithm Analysis course
