package com.interview.programs.interview;

import java.util.*;

public class AltrimatrixSubsetSum {

    public static void main(String[] args) {

        int[] numbers = {1, 2, 3, 4, 5, 6, 7, 0};
        int target = 7;

        List<List<Integer>> result = new ArrayList<>();

        findSubsets(numbers, 0, new ArrayList<>(), result);
        System.out.println("FINAL RESULT:: "+ result);
        result.stream()
                .filter(list -> list.stream()
                        .mapToInt(Integer::intValue)
                        .sum() == target)
                .forEach(System.out::println);
    }

    public static void findSubsets(
            int[] numbers,
            int index,
            List<Integer> current,
            List<List<Integer>> result) {

        if (index == numbers.length) {
            result.add(new ArrayList<>(current));
            return;
        }

        // Include current element
        current.add(numbers[index]);
        System.out.println("Adding:: "+current);

        findSubsets(numbers, index + 1, current, result);

        // Backtracking: remove current element
        current.remove(current.size() - 1);
        System.out.println("Removed:: "+current);

        // Exclude current element
        findSubsets(numbers, index + 1, current, result);
    }
}