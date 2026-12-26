package Strings;
import java.util.*;
public class CountRepString {


        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            String str1 = sc.next();
            int[] freq = new int[26];
            boolean[] visited = new boolean[26];
            StringBuilder ans = new StringBuilder();
            for(char ch: str1.toCharArray())
            {
                freq[ch - 'a']++;
            }
            for(char ch: str1.toCharArray())
            {
                if(!visited[ch - 'a'])
                {
                    visited[ch - 'a'] = true;
                    ans.append(ch);
                    ans.append(freq[ch - 'a']);
                }
            }
            System.out.println(ans);
        }
    }

