package Prefix_Sum;

import java.util.Scanner;
import java.util.HashMap;
public class Subarray_Sum_Equals_K {

        public static void main(String[] args) {

            Scanner sc = new Scanner(System.in);

            int n = sc.nextInt();

            int[] nums = new int[n];

            for (int i = 0; i < n; i++) {
                nums[i] = sc.nextInt();
            }

            int k = sc.nextInt();

            HashMap<Integer, Integer> map = new HashMap<>();

            map.put(0, 1);

            int prefixSum = 0;
            int count = 0;

            for (int i = 0; i < n; i++) {

                prefixSum += nums[i];

                if (map.containsKey(prefixSum - k)) {
                    count += map.get(prefixSum - k);
                }

                map.put(prefixSum, map.getOrDefault(prefixSum, 0) + 1);
            }

            System.out.println(count);

            sc.close();
        }
    }

