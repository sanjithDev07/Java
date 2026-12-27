package Hashing;
import java.util.*;
public class TwoSum {

        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            int n1 = sc.nextInt();
            int[] arr = new int[n1];
            for(int i=0;i<n1;i++)
            {
                arr[i] = sc.nextInt();
            }
            int target = sc.nextInt();
            HashMap<Integer,Integer> map = new HashMap<>();
            for(int i=0;i<n1;i++)
            {
                int val = target - arr[i];
                if(map.containsKey(val))
                {
                    System.out.println(map.get(val)+" "+i);
                    return;
                }
                map.put(arr[i],i);
            }
            System.out.println("No pairs");
        }
    }


