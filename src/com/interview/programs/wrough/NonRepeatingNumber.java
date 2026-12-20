package com.interview.programs.wrough;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collector;
import java.util.stream.Collectors;

public class NonRepeatingNumber {
    public static void main(String[] args) {
        List<Integer> numbers = Arrays.asList(1,2,2,3,4,4,5);

        Map<Integer,Long > frequency = numbers.stream()
                .collect(Collectors.groupingBy(Function.identity(),Collectors.counting()));

        List<Integer> result = frequency.entrySet().stream()
                .filter(entry->entry.getValue()==1)
                .map(Map.Entry::getKey)
                .toList();

        System.out.println(result);

    }
}
