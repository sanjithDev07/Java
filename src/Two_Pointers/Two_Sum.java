package Two_Pointers;

import java.util.*;
public class Two_Sum {


        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            int n = sc.nextInt();
            int[] arr = new int[n];
            for(int i=0;i<n;i++)
            {
                arr[i] = sc.nextInt();
            }
            int target = sc.nextInt();
            int left=0,right=n-1;
            boolean found = false;
            while(left<right)
            {
                int sum = arr[left] + arr[right];
                if(sum==target)
                {
                    System.out.println(left+" "+right);
                    left++;
                    right--;
                    found = true;
                }
                else if(sum > target)
                {
                    right--;
                }
                else {
                    left++;
                }
            }
            if(!found)
            {
                System.out.println("No pairs");
            }
        }
    }
