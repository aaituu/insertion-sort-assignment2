package algorithms;

import metrics.PerformanceTracker;

/**
 * Insertion Sort implementation with optimizations for nearly-sorted data
 * 
 * Time Complexity:
 * - Best Case: O(n) - when array is already sorted
 * - Average Case: O(n²) 
 * - Worst Case: O(n²) - when array is reverse sorted
 * 
 * Space Complexity: O(1) - in-place sorting
 */
public class InsertionSort {
    
    private PerformanceTracker tracker;
    
    public InsertionSort() {
        this.tracker = new PerformanceTracker();
    }
    
    public InsertionSort(PerformanceTracker tracker) {
        this.tracker = tracker;
    }
    
    /**
     * Standard insertion sort implementation
     */
    public void sort(int[] arr) {
        if (arr == null) {
            throw new IllegalArgumentException("Array cannot be null");
        }
        
        if (arr.length <= 1) {
            return; // Already sorted
        }
        
        tracker.reset();
        tracker.startTimer();
        
        for (int i = 1; i < arr.length; i++) {
            int key = arr[i];
            tracker.incrementArrayAccess(); // Reading arr[i]
            
            int j = i - 1;
            
            // Move elements greater than key one position ahead
            while (j >= 0) {
                tracker.incrementComparisons();
                tracker.incrementArrayAccess(); // Reading arr[j]
                
                if (arr[j] > key) {
                    arr[j + 1] = arr[j];
                    tracker.incrementSwaps();
                    tracker.incrementArrayAccess(); // Writing arr[j+1]
                    j--;
                } else {
                    break;
                }
            }
            
            arr[j + 1] = key;
            tracker.incrementArrayAccess(); // Writing final position
        }
        
        tracker.stopTimer();
    }
    
    /**
     * Optimized version with binary search for insertion position
     * Reduces comparisons but not swaps (still O(n²) worst case)
     */
    public void sortWithBinarySearch(int[] arr) {
        if (arr == null) {
            throw new IllegalArgumentException("Array cannot be null");
        }
        
        if (arr.length <= 1) {
            return;
        }
        
        tracker.reset();
        tracker.startTimer();
        
        for (int i = 1; i < arr.length; i++) {
            int key = arr[i];
            tracker.incrementArrayAccess();
            
            // Find insertion position using binary search
            int pos = binarySearchPosition(arr, key, 0, i);
            
            // Shift elements to make room
            for (int j = i; j > pos; j--) {
                arr[j] = arr[j - 1];
                tracker.incrementSwaps();
                tracker.incrementArrayAccess(); // Read and write
            }
            
            arr[pos] = key;
            tracker.incrementArrayAccess();
        }
        
        tracker.stopTimer();
    }
    
    /**
     * Binary search to find insertion position
     */
    private int binarySearchPosition(int[] arr, int key, int low, int high) {
        while (low < high) {
            int mid = low + (high - low) / 2;
            tracker.incrementComparisons();
            tracker.incrementArrayAccess();
            
            if (arr[mid] > key) {
                high = mid;
            } else {
                low = mid + 1;
            }
        }
        return low;
    }
    
    /**
     * Optimized for nearly-sorted data using sentinel
     * Reduces comparisons when data is almost sorted
     */
    public void sortOptimizedForNearlySorted(int[] arr) {
        if (arr == null) {
            throw new IllegalArgumentException("Array cannot be null");
        }
        
        if (arr.length <= 1) {
            return;
        }
        
        tracker.reset();
        tracker.startTimer();
        
        // First pass: check if already sorted (early exit optimization)
        boolean isSorted = true;
        for (int i = 1; i < arr.length; i++) {
            tracker.incrementComparisons();
            tracker.incrementArrayAccess();
            
            if (arr[i] < arr[i - 1]) {
                isSorted = false;
                break;
            }
        }
        
        if (isSorted) {
            tracker.stopTimer();
            return; // Already sorted - O(n) best case!
        }
        
        // Standard insertion sort with optimization
        for (int i = 1; i < arr.length; i++) {
            int key = arr[i];
            tracker.incrementArrayAccess();
            
            // Optimization: if key is already in correct position, skip
            tracker.incrementComparisons();
            tracker.incrementArrayAccess();
            if (key >= arr[i - 1]) {
                continue; // Already in correct position
            }
            
            int j = i - 1;
            while (j >= 0) {
                tracker.incrementComparisons();
                tracker.incrementArrayAccess();
                
                if (arr[j] > key) {
                    arr[j + 1] = arr[j];
                    tracker.incrementSwaps();
                    tracker.incrementArrayAccess();
                    j--;
                } else {
                    break;
                }
            }
            
            arr[j + 1] = key;
            tracker.incrementArrayAccess();
        }
        
        tracker.stopTimer();
    }
    
    public PerformanceTracker getTracker() {
        return tracker;
    }
    
    /**
     * Utility method to check if array is sorted
     */
    public static boolean isSorted(int[] arr) {
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] < arr[i - 1]) {
                return false;
            }
        }
        return true;
    }
}
