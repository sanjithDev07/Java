package Sorting;

import java.util.*;
public class Merge {


        static int[] merge(int left[],int right[],int s1,int s2)
        {
            int newArr[] = new int[s1+s2];
            int i=0,j=0,k=0;
            while(i<s1 && j<s2)
            {
                if(left[i] > right[i])
                {
                    newArr[k++] = right[j++];
                }
                else{
                    newArr[k++] = left[i++];
                }
            }
            while(i<s1)
            {
                newArr[k++] = left[i++];
            }
            while(j<s2)
            {
                newArr[k++] = right[j++];
            }
            return newArr;
        }
        static int[] mergesort(int arr[],int n)
        {
            if(n==1)
            {
                return arr;
            }
            int mid = n/2,j=0;
            int left[] = new int[mid];
            int right[] = new int[n-mid];
            for(int i=0;i<mid;i++)
            {
                left[i] = arr[i];
            }
            for(int i=mid;i<n;i++)
            {
                right[j++] = arr[i];
            }
            left = mergesort(left, mid);
            right = mergesort(right, n-mid);
            return merge(left,right,mid,n-mid);
        }
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            int n;
            n = sc.nextInt();
            int arr[] = new int[n];
            int res[] = new int[n];
            for(int i=0;i<n;i++)
            {
                arr[i] = sc.nextInt();
            }
            res=mergesort(arr, n);
            System.out.println(Arrays.toString(res));
        }

}
