package metrics;

import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;

/**
 * Tracks performance metrics for sorting algorithms
 * Collects comparisons, swaps, array accesses, and execution time
 */
public class PerformanceTracker {
    private long comparisons;
    private long swaps;
    private long arrayAccesses;
    private long startTime;
    private long endTime;
    
    private static List<BenchmarkResult> results = new ArrayList<>();
    
    public PerformanceTracker() {
        reset();
    }
    
    public void reset() {
        comparisons = 0;
        swaps = 0;
        arrayAccesses = 0;
        startTime = 0;
        endTime = 0;
    }
    
    public void startTimer() {
        startTime = System.nanoTime();
    }
    
    public void stopTimer() {
        endTime = System.nanoTime();
    }
    
    public void incrementComparisons() {
        comparisons++;
    }
    
    public void incrementSwaps() {
        swaps++;
    }
    
    public void incrementArrayAccess() {
        arrayAccesses++;
    }
    
    public long getComparisons() {
        return comparisons;
    }
    
    public long getSwaps() {
        return swaps;
    }
    
    public long getArrayAccesses() {
        return arrayAccesses;
    }
    
    public long getExecutionTimeNanos() {
        return endTime - startTime;
    }
    
    public double getExecutionTimeMillis() {
        return (endTime - startTime) / 1_000_000.0;
    }
    
    public void recordResult(String algorithm, int inputSize, String inputType) {
        results.add(new BenchmarkResult(
            algorithm, 
            inputSize, 
            inputType,
            comparisons, 
            swaps, 
            arrayAccesses,
            getExecutionTimeNanos()
        ));
    }
    
    public static void exportToCSV(String filename) throws IOException {
        try (PrintWriter writer = new PrintWriter(new FileWriter(filename))) {
            writer.println("Algorithm,InputSize,InputType,Comparisons,Swaps,ArrayAccesses,TimeNanos,TimeMillis");
            
            for (BenchmarkResult result : results) {
                writer.printf("%s,%d,%s,%d,%d,%d,%d,%.6f%n",
                    result.algorithm,
                    result.inputSize,
                    result.inputType,
                    result.comparisons,
                    result.swaps,
                    result.arrayAccesses,
                    result.timeNanos,
                    result.timeNanos / 1_000_000.0
                );
            }
        }
    }
    
    public void printMetrics() {
        System.out.println("=== Performance Metrics ===");
        System.out.printf("Comparisons:    %,d%n", comparisons);
        System.out.printf("Swaps:          %,d%n", swaps);
        System.out.printf("Array Accesses: %,d%n", arrayAccesses);
        System.out.printf("Execution Time: %.3f ms%n", getExecutionTimeMillis());
    }
    
    private static class BenchmarkResult {
        String algorithm;
        int inputSize;
        String inputType;
        long comparisons;
        long swaps;
        long arrayAccesses;
        long timeNanos;
        
        BenchmarkResult(String algorithm, int inputSize, String inputType,
                       long comparisons, long swaps, long arrayAccesses, long timeNanos) {
            this.algorithm = algorithm;
            this.inputSize = inputSize;
            this.inputType = inputType;
            this.comparisons = comparisons;
            this.swaps = swaps;
            this.arrayAccesses = arrayAccesses;
            this.timeNanos = timeNanos;
        }
    }
}
