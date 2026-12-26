package Strings;

import java.util.*;

public class Group_Anagram {



        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            int n = sc.nextInt();
            String[] str = new String[n];
            for(int i=0;i<n;i++)
            {
                str[i] = sc.next();
            }
            HashMap<String,ArrayList<String>> map =new HashMap<>();
            for(String s:str)
            {
                char[] ch = s.toCharArray();
                Arrays.sort(ch);
                String key = new String(ch);
                map.putIfAbsent(key,new ArrayList<>());
                map.get(key).add(s);
            }
            System.out.println(map);
        }
    }

