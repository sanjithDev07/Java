package Strings;

import java.util.*;
public class first_NonRepChar {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str1 = sc.next();
        int[] freq = new int[26];
        for (char ch : str1.toCharArray()) {
            freq[ch - 'a']++;
        }
        for (char ch : str1.toCharArray()) {
            if (freq[ch - 'a'] == 1) {
                System.out.println(ch + " ");
                return;
            }
        }

    }
}