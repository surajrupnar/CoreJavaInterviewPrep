package com.interview.programs.prac;

public class PalindromSingleWord {
    public static void main(String[] args) {
        System.out.println(isPalindrom("racecar"));
        System.out.println(isPalindrom("hello"));
    }

    public static boolean isPalindrom(String str){
        int left = 0;
        int right = str.length()-1;

        while(left<right){
            if(str.charAt(left) != str.charAt(right)){
                return false;
            }
            left++;
            right--;
        }
        return true;
    }
}

