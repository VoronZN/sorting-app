package com.epam.rd.autotasks;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;
import org.junit.Assert;
import java.util.Arrays;
import java.util.Collection;

@RunWith(Parameterized.class)
public class SortingTest {
    private int[] input;
    private int[] expected;
    private Sorting sorting = new Sorting();

    public SortingTest(int[] input, int[] expected) {
        this.input = input;
        this.expected = expected;
    }

    @Parameterized.Parameters
    public static Collection<Object[]> data() {
        return Arrays.asList(new Object[][]{
            {new int[]{}, new int[]{}},
            {new int[]{5}, new int[]{5}},
            {new int[]{9,8,7,6,5,4,3,2,1,0}, new int[]{0,1,2,3,4,5,6,7,8,9}},
            {new int[]{3,1,4,1,5,9,2,6,5,3,5,8}, new int[]{1,1,2,3,3,4,5,5,5,6,8,9}}
        });
    }

    @Test
    public void testSort() {
        sorting.sort(input);
        Assert.assertArrayEquals(expected, input);
    }
}
