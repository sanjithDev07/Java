package Sliding_window;
import java.util.*;
public class Longest_rep_Char_replacement {

        public static void main(String[] args) {

            String s = "AABABBA";
            int k = 1;

            int[] freq = new int[26];

            int left = 0;
            int maxFreq = 0;
            int maxLength = 0;

            for (int right = 0; right < s.length(); right++) {

                char ch = s.charAt(right);

                freq[ch - 'A']++;

                maxFreq = Math.max(maxFreq, freq[ch - 'A']);

                // Check whether replacements exceed k
                while ((right - left + 1) - maxFreq > k) {

                    freq[s.charAt(left) - 'A']--;

                    left++;
                }

                // Update maximum window length
                maxLength = Math.max(maxLength, right - left + 1);
            }

            System.out.println(maxLength);
        }
    }
