package Sliding_Win_Hashing;

import java.util.HashSet;
import java.util.Scanner;

public class Longest_Substring_Without_Repeating_Characters {

    public static  int lengthOfLongestSubstring(String s) {
        HashSet<Character> set = new HashSet<>();
        int left = 0;
        int maxLength = 0;
        for (int right = 0; right < s.length(); right++) {

            // Remove duplicates
            while (set.contains(s.charAt(right))) {
                set.remove(s.charAt(left));
                left++;
            }
            // Add current character
            set.add(s.charAt(right));
            // Calculate window length
            maxLength = Math.max(maxLength, right - left + 1);
        }

        return maxLength;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        int finallen =  lengthOfLongestSubstring(str);
        System.out.println(finallen+" ");
    }
}

