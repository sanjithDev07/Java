package Hashing;
import java.util.*;
public class SubArrayEqualtoTarget {

        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            int n1 = sc.nextInt();
            int[] arr = new int[n1];
            for(int i=0;i<n1;i++)
            {
                arr[i] = sc.nextInt();
            }
            int sum = 0, cnt = 0;
            int target = sc.nextInt();
            Map<Integer,Integer> map = new HashMap<>();
            map.put(0,1);
            for(int num:arr)
            {
                sum += num;
                if(map.containsKey(sum-target))
                {
                    cnt += map.get(sum-target);
                }
                if(map.containsKey(sum))
                {
                    map.put(sum,map.get(sum)+1);
                }
                else{
                    map.put(sum,1);
                }
            }
            System.out.println(cnt);
        }
    }

//up to date