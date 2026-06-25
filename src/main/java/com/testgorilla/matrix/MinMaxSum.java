package com.testgorilla.matrix;

import java.util.Arrays;
import java.util.Scanner;

public class MinMaxSum {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int num = scanner.nextInt();
        int[] arr = new int[num];
        for (int i = 0; i < num; i++) {
            arr[i] = scanner.nextInt();
        }
        int k = scanner.nextInt();
        int[] result = sumMinMax(num, arr, k);
        System.out.println(Arrays.toString(result));
    }

    public static int[] sumMinMax(int n, int[] arr, int k) {
        if (n != arr.length) {
            return new int[]{0,0};
        }
        else if (n < 2) {
            return new int[]{0,0};
        }
        else if (k >= n) {
            return new int[]{0,0};
        }

        int[] minValues = arr;
        int[] maxValues = arr;

        // Remove the min and max k values from array
        for (int i = 0; i < k; i++) {
            int[] tempMinValues = minValues;
            minValues = Arrays.stream(tempMinValues).filter(e -> e!=getMinValue(tempMinValues)).toArray();
            int[] tempMaxValues = maxValues;
            maxValues = Arrays.stream(tempMaxValues).filter(e -> e!=getMaxValue(tempMaxValues)).toArray();
        }

        // Get the min and max sums
        int minSum = Arrays.stream(minValues).sum();
        int maxSum = Arrays.stream(maxValues).sum();
        return new int[]{minSum, maxSum};
    }

    private static int getMinValue(int[] arr) {
        return Arrays.stream(arr).max().getAsInt();
    }

    private static int getMaxValue(int[] arr) {
        return Arrays.stream(arr).min().getAsInt();
    }
}
