package Sliding_Win_Hashing;
import java.util.HashSet;
public class Max_Subarr_of_size_K {
        public static long maximumSubarraySum(int[] nums, int k) {

            HashSet<Integer> set = new HashSet<>();

            int left = 0;
            long sum = 0;
            long maxSum = 0;

            for (int right = 0; right < nums.length; right++) {

                // Remove duplicates
                while (set.contains(nums[right])) {
                    set.remove(nums[left]);
                    sum -= nums[left];
                    left++;
                }

                // Add current element
                set.add(nums[right]);
                sum += nums[right];

                // Maintain window size k
                if (right - left + 1 > k) {
                    set.remove(nums[left]);
                    sum -= nums[left];
                    left++;
                }

                // Check valid window
                if (right - left + 1 == k) {
                    maxSum = Math.max(maxSum, sum);
                }
            }

            return maxSum;
        }

        public static void main(String[] args) {
            int[] nums = {1, 5, 4, 2, 9, 9, 9};
            int k = 3;

            System.out.println(maximumSubarraySum(nums, k));
        }
    }
