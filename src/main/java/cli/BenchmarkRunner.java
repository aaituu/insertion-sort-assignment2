package cli;
import algorithms.InsertionSort;
import metrics.PerformanceTracker;
import java.util.Arrays;
import java.util.Random;

public class BenchmarkRunner {
    
    private static final int[] INPUT_SIZES = {100, 1000, 10000, 50000};
    private static final int WARMUP_RUNS = 3;
    private static final int BENCHMARK_RUNS = 5;
    
    public static void main(String[] args) {
        System.out.println("╔═══════════════════════════════════════════════════════════╗");
        System.out.println("║        Insertion Sort - Performance Benchmark            ║");
        System.out.println("╚═══════════════════════════════════════════════════════════╝");
        System.out.println();
        
        PerformanceTracker globalTracker = new PerformanceTracker();
        
        for (int size : INPUT_SIZES) {
            System.out.printf("%n═══ Input Size: %,d ═══%n", size);
            
            // Test different input types
            benchmarkInputType("Random", size, generateRandom(size), globalTracker);
            benchmarkInputType("Sorted", size, generateSorted(size), globalTracker);
            benchmarkInputType("Reverse", size, generateReverse(size), globalTracker);
            benchmarkInputType("Nearly Sorted", size, generateNearlySorted(size), globalTracker);
        }
        
        // Export results
        try {
            PerformanceTracker.exportToCSV("benchmarks/results/insertion_sort_results.csv");
            System.out.println("\n✓ Results exported to: benchmarks/results/insertion_sort_results.csv");
        } catch (Exception e) {
            System.err.println("Error exporting results: " + e.getMessage());
        }
    }
    
    private static void benchmarkInputType(String type, int size, int[] template, 
                                           PerformanceTracker globalTracker) {
        System.out.printf("%n  Testing: %s data...%n", type);
        
        // Warmup
        for (int i = 0; i < WARMUP_RUNS; i++) {
            int[] arr = Arrays.copyOf(template, template.length);
            InsertionSort sorter = new InsertionSort();
            sorter.sort(arr);
        }
        
        // Actual benchmark
        long totalTime = 0;
        long totalComparisons = 0;
        long totalSwaps = 0;
        
        for (int i = 0; i < BENCHMARK_RUNS; i++) {
            int[] arr = Arrays.copyOf(template, template.length);
            InsertionSort sorter = new InsertionSort();
            sorter.sort(arr);
            
            PerformanceTracker tracker = sorter.getTracker();
            totalTime += tracker.getExecutionTimeNanos();
            totalComparisons += tracker.getComparisons();
            totalSwaps += tracker.getSwaps();
        }
        
        long avgTime = totalTime / BENCHMARK_RUNS;
        long avgComparisons = totalComparisons / BENCHMARK_RUNS;
        long avgSwaps = totalSwaps / BENCHMARK_RUNS;
        
        System.out.printf("    Time:        %.3f ms%n", avgTime / 1_000_000.0);
        System.out.printf("    Comparisons: %,d%n", avgComparisons);
        System.out.printf("    Swaps:       %,d%n", avgSwaps);
        
        // Record for CSV export
        PerformanceTracker tempTracker = new PerformanceTracker();
        tempTracker.reset();
        // Manually set values for recording
        for (int i = 0; i < avgComparisons; i++) tempTracker.incrementComparisons();
        for (int i = 0; i < avgSwaps; i++) tempTracker.incrementSwaps();
        tempTracker.recordResult("InsertionSort", size, type);
    }
    
    private static int[] generateRandom(int size) {
        Random rand = new Random(42);
        int[] arr = new int[size];
        for (int i = 0; i < size; i++) {
            arr[i] = rand.nextInt(size * 10);
        }
        return arr;
    }
    
    private static int[] generateSorted(int size) {
        int[] arr = new int[size];
        for (int i = 0; i < size; i++) {
            arr[i] = i;
        }
        return arr;
    }
    
    private static int[] generateReverse(int size) {
        int[] arr = new int[size];
        for (int i = 0; i < size; i++) {
            arr[i] = size - i;
        }
        return arr;
    }
    
    private static int[] generateNearlySorted(int size) {
        int[] arr = generateSorted(size);
        Random rand = new Random(42);
        // Swap 5% of elements
        int swaps = size / 20;
        for (int i = 0; i < swaps; i++) {
            int idx1 = rand.nextInt(size);
            int idx2 = rand.nextInt(size);
            int temp = arr[idx1];
            arr[idx1] = arr[idx2];
            arr[idx2] = temp;
        }
        return arr;
    }
}
