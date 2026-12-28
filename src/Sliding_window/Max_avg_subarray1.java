package Sliding_window;
import java.util.*;
public class Max_avg_subarray1 {
        public static double findMaxAverage(int[] nums, int k) {
            int sum = 0;
            for (int i = 0; i < k; i++) {
                sum += nums[i];
            }
            int maxSum = sum;
            // Sliding window
            for (int i = k; i < nums.length; i++) {
                // Remove outgoing element
                sum -= nums[i - k];
                // Add incoming element
                sum += nums[i];
                maxSum = Math.max(maxSum, sum);
            }
            return (double) maxSum / k;
        }
        public static void main(String[] args){
            Scanner sc = new Scanner(System.in);
            int N  = sc.nextInt();
            int arr[] = new int[N];
            for(int i=0;i<N;i++){
                arr[i] = sc.nextInt();
            }
            int k = sc.nextInt();
            double result = findMaxAverage(arr,k);
            System.out.print(result +" ");
        }
    }

