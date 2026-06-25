package com.testgorilla.matrix;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class MinMaxSumTest {

    @Test
    void testSumMinMax_GivenNEqualsTwoAndKEqualsOne_ReturnTheSameArray() {
        int n = 2;
        int[] arr = new int[]{3, 7};
        int k = 1;
        int[] actual = MinMaxSum.sumMinMax(n, arr, k);
        assertArrayEquals(new int[]{3,7}, actual);
    }

    @Test
    void testSumMinMax_GivenNEqualsFiveAndKEqualsTwo_ReturnsSixAndFifteen() {
        int n = 5;
        int[] arr = new int[]{1, 2, 3, 5, 7};
        int k = 2;
        int[] actual = MinMaxSum.sumMinMax(n, arr, k);
        assertArrayEquals(new int[]{6,15}, actual);
    }

    @Test
    void testSumMinMax_GivenNEqualsSevenAndKEqualsThree_ReturnsTenAndTwentyTwo() {
        int n = 7;
        int[] arr = new int[]{1, 2, 3, 4, 5, 6, 7};
        int k = 3;
        int[] actual = MinMaxSum.sumMinMax(n, arr, k);
        assertArrayEquals(new int[]{10,22}, actual);
    }

    @Test
    void testSumMinMax_GivenNEqualsOneAndKEqualsZero_ReturnsZeroAndZero() {
        int n = 1;
        int[] arr = new int[]{5};
        int k = 0;
        int[] actual = MinMaxSum.sumMinMax(n, arr, k);
        assertArrayEquals(new int[]{0,0}, actual);
    }

    @Test
    void testSumMinMax_GivenNIsNotEqualToArrLength_ReturnsZeroAndZero() {
        int n = 5;
        int[] arr = new int[]{1, 2, 3, 4, 5, 6, 7};
        int k = 3;
        int[] actual = MinMaxSum.sumMinMax(n, arr, k);
        assertArrayEquals(new int[]{0,0}, actual);
    }

    @Test
    void testSumMinMax_GivenKIsEqualToN_ReturnsZeroAndZero() {
        int n = 3;
        int[] arr = new int[]{1, 2, 3};
        int k = 3;
        int[] actual = MinMaxSum.sumMinMax(n, arr, k);
        assertArrayEquals(new int[]{0,0}, actual);
    }
}