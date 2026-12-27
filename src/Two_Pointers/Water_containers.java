package Two_Pointers;

import java.util.*;
public class Water_containers {


        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            int n = sc.nextInt();
            int[] arr = new int[n];//1 8 6 2 5 4 8 3 7
            for(int i=0;i<n;i++)
            {
                arr[i] = sc.nextInt();
            }
            int left=0,right=n-1;
            int max = 0;
            while(left<right)
            {
                int height = Math.min(arr[left],arr[right]);
                int width = right-left;
                int area = height*width;
                max = Math.max(area,max);
                if(arr[left] < arr[right])
                {
                    left++;
                }
                else
                {
                    right--;
                }
            }
            System.out.println(max);
        }
    }

