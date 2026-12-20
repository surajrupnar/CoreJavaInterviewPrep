package com.interview.programs.prac;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

import static java.util.stream.Collectors.toList;

public class ShowListDoesNotContainLetter {
    public static void main(String[] args) {
        List<String> names= Arrays.asList("Amit", "Neha", "Ravi", "Tina", "Pooja");

        List<String> result = names.stream()
                .filter(name->!name.toLowerCase().contains("t"))
                .sorted(Comparator.naturalOrder())
                        .toList();
        System.out.println(result);
    }
}
