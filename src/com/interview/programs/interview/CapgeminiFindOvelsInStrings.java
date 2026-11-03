package com.interview.programs.interview;

import java.util.List;
import java.util.stream.Collectors;

public class    CapgeminiFindOvelsInStrings {
    public static void main(String[] args) {

            String input = "Hello World";

          List<Character> vowels = input.chars()
                  .mapToObj(c->(char)c)
                  .filter(c->"aeiouAEIOU".indexOf(c)!=-1)
                  .collect(Collectors.toList());

          System.out.println(vowels);

    }
}
