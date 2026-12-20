package com.interview.programs.interview;

import java.util.Arrays;

public class FlagEPAM {

        public static int[] processArray(int[] arr) {

            int[] result = new int[arr.length - 1];

            for (int i = 0; i < arr.length - 1; i++) {

                if (arr[i] >= arr[i + 1]) {
                    result[i] = 1;
                } else {
                    result[i] = 0;
                }
            }

            return result;
        }

        public static void main(String[] args) {

            int[] input = {3, 2, 7, 7, 9, 3};

            int[] output = processArray(input);

            System.out.println(Arrays.toString(output));
        }

}
