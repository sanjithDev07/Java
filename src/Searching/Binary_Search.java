package Searching;

import java.util.Scanner;

public class Binary_Search {

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        int arr[] = new int[N];
        for(int i=0;i<N;i++){
            arr[i] = sc.nextInt();
        }
        int target = sc.nextInt();
        int low =0,high = N-1,mid;

        while(low<=high){
            mid = (low+high)/2;
            if(arr[mid] == target){
                System.out.println(mid+" ");
                return;
            }
            if(arr[mid]<target){
                high = mid-1;
            }
            else{
                low = mid +1;
            }
        }
    }
}
