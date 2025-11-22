package behavioral.strategy;

import java.util.Arrays;

/**
 * Strategy Pattern - Sorting Algorithms Example
 * 
 * Demonstrates how different sorting algorithms can be swapped at runtime
 */

// ============================================================================
// STRATEGY INTERFACE
// ============================================================================

/**
 * Strategy Interface for sorting algorithms
 */
interface SortStrategy {
    void sort(int[] array);

    String getAlgorithmName();
}

// ============================================================================
// CONCRETE STRATEGIES
// ============================================================================

/**
 * Bubble Sort Strategy
 */
class BubbleSortStrategy implements SortStrategy {

    @Override
    public void sort(int[] array) {
        System.out.println("🔵 Using Bubble Sort...");
        int n = array.length;
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (array[j] > array[j + 1]) {
                    // Swap
                    int temp = array[j];
                    array[j] = array[j + 1];
                    array[j + 1] = temp;
                }
            }
        }
        System.out.println("   Time Complexity: O(n²)");
        System.out.println("   Best for: Small datasets");
    }

    @Override
    public String getAlgorithmName() {
        return "Bubble Sort";
    }
}

/**
 * Quick Sort Strategy
 */
class QuickSortStrategy implements SortStrategy {

    @Override
    public void sort(int[] array) {
        System.out.println("⚡ Using Quick Sort...");
        quickSort(array, 0, array.length - 1);
        System.out.println("   Time Complexity: O(n log n)");
        System.out.println("   Best for: Large datasets");
    }

    private void quickSort(int[] array, int low, int high) {
        if (low < high) {
            int pi = partition(array, low, high);
            quickSort(array, low, pi - 1);
            quickSort(array, pi + 1, high);
        }
    }

    private int partition(int[] array, int low, int high) {
        int pivot = array[high];
        int i = (low - 1);

        for (int j = low; j < high; j++) {
            if (array[j] < pivot) {
                i++;
                int temp = array[i];
                array[i] = array[j];
                array[j] = temp;
            }
        }

        int temp = array[i + 1];
        array[i + 1] = array[high];
        array[high] = temp;

        return i + 1;
    }

    @Override
    public String getAlgorithmName() {
        return "Quick Sort";
    }
}

/**
 * Merge Sort Strategy
 */
class MergeSortStrategy implements SortStrategy {

    @Override
    public void sort(int[] array) {
        System.out.println("🔀 Using Merge Sort...");
        mergeSort(array, 0, array.length - 1);
        System.out.println("   Time Complexity: O(n log n)");
        System.out.println("   Best for: Stable sorting required");
    }

    private void mergeSort(int[] array, int left, int right) {
        if (left < right) {
            int mid = (left + right) / 2;
            mergeSort(array, left, mid);
            mergeSort(array, mid + 1, right);
            merge(array, left, mid, right);
        }
    }

    private void merge(int[] array, int left, int mid, int right) {
        int n1 = mid - left + 1;
        int n2 = right - mid;

        int[] L = new int[n1];
        int[] R = new int[n2];

        System.arraycopy(array, left, L, 0, n1);
        System.arraycopy(array, mid + 1, R, 0, n2);

        int i = 0, j = 0, k = left;

        while (i < n1 && j < n2) {
            if (L[i] <= R[j]) {
                array[k++] = L[i++];
            } else {
                array[k++] = R[j++];
            }
        }

        while (i < n1)
            array[k++] = L[i++];
        while (j < n2)
            array[k++] = R[j++];
    }

    @Override
    public String getAlgorithmName() {
        return "Merge Sort";
    }
}

// ============================================================================
// CONTEXT
// ============================================================================

/**
 * Context - Sorter that uses a sorting strategy
 */
class Sorter {
    private SortStrategy strategy;

    public void setStrategy(SortStrategy strategy) {
        this.strategy = strategy;
    }

    public void performSort(int[] array) {
        if (strategy == null) {
            System.out.println("❌ No sorting strategy set!");
            return;
        }

        System.out.println("\n📊 Array before sorting: " + Arrays.toString(array));
        System.out.println("   Algorithm: " + strategy.getAlgorithmName());

        long startTime = System.nanoTime();
        strategy.sort(array);
        long endTime = System.nanoTime();

        System.out.println("   Sorted array: " + Arrays.toString(array));
        System.out.println("   Execution time: " + (endTime - startTime) / 1000 + " microseconds");
    }
}

// ============================================================================
// DEMO
// ============================================================================

/**
 * Demo class showing different sorting strategies
 */
public class SortingStrategyDemo {

    public static void main(String[] args) {
        System.out.println("=== Strategy Pattern Demo - Sorting Algorithms ===\n");

        Sorter sorter = new Sorter();

        // Example 1: Bubble Sort
        System.out.println("--- Example 1: Bubble Sort (Small Array) ---");
        int[] smallArray = { 64, 34, 25, 12, 22, 11, 90 };
        sorter.setStrategy(new BubbleSortStrategy());
        sorter.performSort(smallArray.clone());

        // Example 2: Quick Sort
        System.out.println("\n--- Example 2: Quick Sort (Large Array) ---");
        int[] largeArray = { 64, 34, 25, 12, 22, 11, 90, 88, 45, 50, 33, 77 };
        sorter.setStrategy(new QuickSortStrategy());
        sorter.performSort(largeArray.clone());

        // Example 3: Merge Sort
        System.out.println("\n--- Example 3: Merge Sort (Stability Required) ---");
        int[] stableArray = { 38, 27, 43, 3, 9, 82, 10 };
        sorter.setStrategy(new MergeSortStrategy());
        sorter.performSort(stableArray.clone());

        // Example 4: Comparing strategies
        System.out.println("\n--- Example 4: Comparing All Strategies ---");
        int[] testArray = { 5, 2, 8, 1, 9, 3, 7, 4, 6 };

        System.out.println("\n🔵 Test 1: Bubble Sort");
        sorter.setStrategy(new BubbleSortStrategy());
        sorter.performSort(testArray.clone());

        System.out.println("\n⚡ Test 2: Quick Sort");
        sorter.setStrategy(new QuickSortStrategy());
        sorter.performSort(testArray.clone());

        System.out.println("\n🔀 Test 3: Merge Sort");
        sorter.setStrategy(new MergeSortStrategy());
        sorter.performSort(testArray.clone());

        System.out.println("\n✅ Demo completed!");
    }
}
