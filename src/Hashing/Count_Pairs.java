package Hashing;
import java.util.*;
public class Count_Pairs{

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n1 = sc.nextInt();
        int[] arr = new int[n1];
        for(int i=0;i<n1;i++)
        {
            arr[i] = sc.nextInt();
        }
        int rem = 0, cnt = 0;
        int target = sc.nextInt();
        Map<Integer,Integer> map = new HashMap<>();
        map.put(0,1);
        for(int num:arr)
        {
            rem = target -num;
            if(map.containsKey(rem))
            {
                cnt += map.get(rem);
            }
            if(map.containsKey(num))
            {
                map.put(num,map.get(num)+1);
            }
            else{
                map.put(num,1);
            }
        }
        System.out.println(cnt);
    }
}


