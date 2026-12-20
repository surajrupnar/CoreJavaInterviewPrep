package com.interview.programs.wrough;

import java.util.LinkedHashMap;
import java.util.Map;

public class NonRepeatingChar {
    public static void main(String[] args) {
        String str = "swiss";

        Map<Character, Integer> frequency = new LinkedHashMap<>();
        for (char ch : str.toLowerCase().toCharArray()) {
            frequency.put(ch, frequency.getOrDefault(ch, 0) + 1);
        }

        for (Map.Entry<Character, Integer> entity : frequency.entrySet()) {
            if (entity.getValue() == 1) {
                System.out.println(entity.getKey());
                break;
            }

        }
    }
}
