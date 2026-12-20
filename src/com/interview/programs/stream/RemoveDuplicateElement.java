package com.interview.programs.stream;

import java.net.Inet4Address;

import java.util.*;
import java.util.stream.Stream;

public class RemoveDuplicateElement {
    public static void main(String[] args) {

        List<Integer> number1 = Arrays.asList(1,2,2,3,4);
        List<Integer> number2 = Arrays.asList(3,4,4,5,6);
        Set<Integer> sortedNumber= new HashSet<>();

        List<Integer> result = Stream.of(number1,number2)
                .flatMap(List::stream)
                .filter(n-> !sortedNumber.add(n))
                .distinct()
                .toList();

        System.out.println(result);
     }
}
