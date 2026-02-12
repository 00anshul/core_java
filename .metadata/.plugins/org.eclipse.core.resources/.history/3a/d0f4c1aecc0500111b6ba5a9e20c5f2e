package PRAC_PROBLEMS;

import java.util.*;

public class Solution1 {

    // -------- MAIN (for testing if needed) ----------
    public static void main(String[] args) {
        String data = "0110";
        int maxFlips = 2;

        System.out.println(getMinInversions(data, maxFlips));
    }

    // -------- REQUIRED FUNCTION ----------
    public static int getMinInversions(String data, int maxFlips) {

        char[] arr = data.toCharArray();
        int n = arr.length;

        int currentInversions = countInversions(arr);

        // perform at most maxFlips operations
        for (int flip = 0; flip < maxFlips; flip++) {

            int[] onesLeft = new int[n];
            int[] zerosRight = new int[n];

            // count ones to the left
            int ones = 0;
            for (int i = 0; i < n; i++) {
                onesLeft[i] = ones;
                if (arr[i] == '1') ones++;
            }

            // count zeros to the right
            int zeros = 0;
            for (int i = n - 1; i >= 0; i--) {
                zerosRight[i] = zeros;
                if (arr[i] == '0') zeros++;
            }

            int bestIndex = -1;
            int bestDelta = 0;

            // find flip giving maximum inversion reduction
            for (int i = 0; i < n; i++) {
                int delta;

                if (arr[i] == '1') {
                    // flipping 1 -> 0
                    delta = onesLeft[i] - zerosRight[i];
                } else {
                    // flipping 0 -> 1
                    delta = zerosRight[i] - onesLeft[i];
                }

                if (delta < bestDelta) {
                    bestDelta = delta;
                    bestIndex = i;
                }
            }

            // no improvement possible
            if (bestIndex == -1) break;

            // apply flip
            arr[bestIndex] = (arr[bestIndex] == '1') ? '0' : '1';
            currentInversions += bestDelta;
        }

        return currentInversions;
    }

    // -------- HELPER ----------
    private static int countInversions(char[] arr) {
        int ones = 0;
        int inversions = 0;

        for (char c : arr) {
            if (c == '1') {
                ones++;
            } else {
                inversions += ones;
            }
        }
        return inversions;
    }
}
