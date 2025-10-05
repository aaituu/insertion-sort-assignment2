package algorithms;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.*;

import java.util.Arrays;
import java.util.Random;

class InsertionSortTest {
    
    private InsertionSort sorter;
    
    @BeforeEach
    void setUp() {
        sorter = new InsertionSort();
    }
    
    @Test
    void testEmptyArray() {
        int[] arr = {};
        sorter.sort(arr);
        assertEquals(0, arr.length);
    }
    
    @Test
    void testSingleElement() {
        int[] arr = {5};
        sorter.sort(arr);
        assertArrayEquals(new int[]{5}, arr);
    }
    
    @Test
    void testAlreadySorted() {
        int[] arr = {1, 2, 3, 4, 5};
        sorter.sort(arr);
        assertArrayEquals(new int[]{1, 2, 3, 4, 5}, arr);
        assertTrue(InsertionSort.isSorted(arr));
    }
    
    @Test
    void testReverseSorted() {
        int[] arr = {5, 4, 3, 2, 1};
        sorter.sort(arr);
        assertArrayEquals(new int[]{1, 2, 3, 4, 5}, arr);
        assertTrue(InsertionSort.isSorted(arr));
    }
    
    @Test
    void testDuplicates() {
        int[] arr = {3, 1, 4, 1, 5, 9, 2, 6, 5, 3};
        sorter.sort(arr);
        assertTrue(InsertionSort.isSorted(arr));
    }
    
    @Test
    void testAllSameElements() {
        int[] arr = {7, 7, 7, 7, 7};
        sorter.sort(arr);
        assertArrayEquals(new int[]{7, 7, 7, 7, 7}, arr);
    }
    
    @Test
    void testNegativeNumbers() {
        int[] arr = {-3, -1, -4, -1, -5};
        sorter.sort(arr);
        assertArrayEquals(new int[]{-5, -4, -3, -1, -1}, arr);
    }
    
    @Test
    void testMixedPositiveNegative() {
        int[] arr = {3, -1, 4, -5, 0, 2};
        sorter.sort(arr);
        assertArrayEquals(new int[]{-5, -1, 0, 2, 3, 4}, arr);
    }
    
    @Test
    void testNullArray() {
        assertThrows(IllegalArgumentException.class, () -> {
            sorter.sort(null);
        });
    }
    
    @Test
    void testLargeRandomArray() {
        Random rand = new Random(42);
        int[] arr = new int[100];
        for (int i = 0; i < arr.length; i++) {
            arr[i] = rand.nextInt(10000);
        }
        
        sorter.sort(arr);
        assertTrue(InsertionSort.isSorted(arr));
    }
    
    @Test
    void testBinarySearchOptimization() {
        int[] arr = {5, 2, 8, 1, 9};
        sorter.sortWithBinarySearch(arr);
        assertArrayEquals(new int[]{1, 2, 5, 8, 9}, arr);
        assertTrue(InsertionSort.isSorted(arr));
    }
    
    @Test
    void testNearlySortedOptimization() {
        int[] arr = {1, 2, 3, 5, 4, 6, 7};
        sorter.sortOptimizedForNearlySorted(arr);
        assertArrayEquals(new int[]{1, 2, 3, 4, 5, 6, 7}, arr);
        assertTrue(InsertionSort.isSorted(arr));
    }
    
    @Test
    void testCompareWithJavaSort() {
        Random rand = new Random(123);
        int[] arr1 = new int[100];
        int[] arr2 = new int[100];
        
        for (int i = 0; i < arr1.length; i++) {
            arr1[i] = arr2[i] = rand.nextInt(1000);
        }
        
        sorter.sort(arr1);
        Arrays.sort(arr2);
        
        assertArrayEquals(arr2, arr1);
    }
}
