package Prefix_Sum;


import java.util.Scanner;
public class Find_pivot_ind {

        public static int pivotIndex(int[] nums) {
            int totalSum = 0;
                                                          // Calculate the total sum of the array
            for (int num : nums) {
                totalSum += num;
            }
            int leftSum = 0;
                                                                 // Traverse the array
            for (int i = 0; i < nums.length; i++) {
                                                                   // Calculate the right sum
                int rightSum = totalSum - leftSum - nums[i];
                                                                   // Check whether left sum equals right sum
                if (leftSum == rightSum) {
                    return i;
                }
                                                                         // Update left sum
                leftSum += nums[i];
            }
                                                                      // Return -1 if no pivot index is found
            return -1;
        }

        public static void main(String[] args) {

            Scanner sc = new Scanner(System.in);

            // INPUT: Enter the size of the array
            int n = sc.nextInt();

            int[] nums = new int[n];

            // INPUT: Enter the array elements
            for (int i = 0; i < n; i++) {
                nums[i] = sc.nextInt();
            }

            // Find the pivot index
            int result = pivotIndex(nums);

            // OUTPUT: Print the pivot index
            System.out.println(result);

            sc.close();
        }
    }


