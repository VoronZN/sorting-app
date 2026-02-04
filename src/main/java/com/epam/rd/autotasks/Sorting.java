package com.epam.rd.autotasks;
import java.util.Arrays;

/**
 * Utility class for sorting integer arrays.
 */
public class Sorting {
    /**
     * Sorts an integer array in ascending order.
     * @param array The array to be sorted.
     */
    public void sort(int[] array) {
        if (array == null) throw new IllegalArgumentException();
        Arrays.sort(array);
    }
}
