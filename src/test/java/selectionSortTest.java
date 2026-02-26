package src.test.java;

// public class selectionSortTest {
    import org.junit.jupiter.api.Test;

import src.main.java.selectionSort;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;

public class selectionSortTest {
    



// public class SelectionSortTest {

    @Test
    void testUnsortedArray() {
        int[] arr = {64, 25, 12, 22, 11};
        int[] expected = {11, 12, 22, 25, 64};

        selectionSort.selectionSort(arr);

        assertArrayEquals(expected, arr);
    }

    @Test
    void testAlreadySorted() {
        int[] arr = {1, 2, 3, 4};
        int[] expected = {1, 2, 3, 4};

        selectionSort.selectionSort(arr);

        assertArrayEquals(expected, arr);
    }

    @Test
    void testWithDuplicates() {
        int[] arr = {3, 1, 2, 1};
        int[] expected = {1, 1, 2, 3};

        selectionSort.selectionSort(arr);

        assertArrayEquals(expected, arr);
    }

}
