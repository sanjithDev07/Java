package Sliding_Win_Hashing;
import java.util.*;
public class Max_no_Vow_in_a_Substr_of_Gn_len {
        static boolean isVowel(char ch) {
            return "aeiouAEIOU".indexOf(ch) != -1;
        }
        public static void main(String[] args) {
            String s = "abciiidef";
            int k = 3;
            int count = 0;
            int maxCount = 0;
            // Calculate vowels in the first window
            for (int i = 0; i < k; i++) {
                if (isVowel(s.charAt(i))) {
                    count++;
                }
            }
            maxCount = count;
            // Sliding window
            for (int i = k; i < s.length(); i++) {
                // Remove outgoing character
                if (isVowel(s.charAt(i - k))) {
                    count--;
                }
                // Add incoming character
                if (isVowel(s.charAt(i))) {
                    count++;
                }
                maxCount = Math.max(maxCount, count);
            }

            System.out.println(maxCount);
        }
    }

