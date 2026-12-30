package Searching;

import java.util.Scanner;

public class Sq_of_Sorted_array {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        int arr[] = new int[N];
        for(int i=0;i<N;i++){
            arr[i] = sc.nextInt();
        }

        int res[] = new int[N];
        int low =0;
        int high = N-1;
        for(int ind=N-1;ind>=0;ind--){
            int left = arr[low]*arr[low];
            int right = arr[high]*arr[high];
            if(left>right){
                res[ind] = left;
                low++;
            }
            else{
                res[ind] = right;
                high--;
            }

        }
        for(int i:res){

            System.out.print(i+" ");
        }
    }
}
