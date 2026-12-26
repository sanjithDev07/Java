package Strings;

import java.util.*;
public class Palindrome {

        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            String str = sc.next();
            char[] arr = str.toCharArray();
            int i=0,j=arr.length-1;
            while(i<j)
            {
                if(arr[i] != arr[j])
                {
                    System.out.println("Not a palindrome");
                    return;
                }
                i++;
                j--;
            }
            System.out.println("Palindrome");
        }
    }

