package Searching;
import java.util.*;


public class Search_Insert_Position {
   public static void main(String[] args){
       Scanner sc = new Scanner(System.in);
       int N = sc.nextInt();
       int arr[] = new int[N];
       for(int i=0;i<N;i++){
           arr[i] = sc.nextInt();
       }
       int target = sc.nextInt();
       int low =0,high = N,mid;
       while(low<N && low <=high){
           mid = (low+high)/2;
           if(arr[mid] ==target){
               System.out.println(mid);
               return;
           }
           else if(arr[mid]<target){
               low = mid+1;
           }
           else{
               high = mid -1;
           }

       }
       System.out.println(low);

   }
}
