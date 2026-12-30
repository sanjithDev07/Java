package Searching;

import java.util.Arrays;
public class First_Occ_Last_Occ {




        public int fun1(int[] nums, int target) {
            int res = -1, low = 0, high = nums.length - 1;
            while (low <= high) {
                int mid = low + (high - low) / 2;
                if (nums[mid] == target) {
                    res = mid;
                    high = mid - 1;
                } else if (nums[mid] > target) {
                    high = mid - 1;
                } else {
                    low = mid + 1;
                }
            }
            return res;
        }

        public int fun2(int[] nums, int target) {
            int res = -1, low = 0, high = nums.length - 1;
            while (low <= high) {
                int mid = low + (high - low) / 2;
                if (nums[mid] == target) {
                    res = mid;
                    low = mid + 1;
                } else if (nums[mid] > target) {
                    high = mid - 1;
                } else {
                    low = mid + 1;
                }
            }
            return res;
        }

        public int[] searchRange(int[] nums, int target) {
            int first = fun1(nums, target);
            int last = fun2(nums, target);
            return new int[]{first, last};
        }

        public static void main(String[] args) {
            First_Occ_Last_Occ sol = new First_Occ_Last_Occ();

            int[] nums1 = {5, 7, 7, 8, 8, 10};
            int target1 = 8;
            System.out.println("Output 1: " + Arrays.toString(sol.searchRange(nums1, target1)));

            int[] nums2 = {5, 7, 7, 8, 8, 10};
            int target2 = 6;
            System.out.println("Output 2: " + Arrays.toString(sol.searchRange(nums2, target2)));

            int[] nums3 = {};
            int target3 = 0;
            System.out.println("Output 3: " + Arrays.toString(sol.searchRange(nums3, target3)));
        }
    }


