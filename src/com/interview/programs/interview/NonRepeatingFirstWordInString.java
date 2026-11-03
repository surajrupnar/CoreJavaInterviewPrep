package com.interview.programs.interview;

import java.util.LinkedHashMap;
import java.util.Map;

public class NonRepeatingFirstWordInString {
    public static void main(String[] args) {
        String str = "aacdbcbdzefopepm";

        Map<Character, Integer> frequency = new LinkedHashMap<>();

        for(char ch : str.toCharArray()){
                frequency.put(ch, frequency.getOrDefault(ch,0)+1);
        }

       for(Map.Entry<Character, Integer> entry : frequency.entrySet()){
           if(entry.getValue()==1){
               System.out.println(entry.getKey());
               break;
           }
       }
    }
}
