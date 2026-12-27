package Hashing;
import java.util.*;

public class LongestConsseq {


        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            int n1 = sc.nextInt();
            int[] arr = new int[n1];
            for(int i=0;i<n1;i++)
            {
                arr[i] = sc.nextInt();
            }
            HashSet<Integer> set = new HashSet<>();
            for(int i:arr)
            {
                set.add(i);
            }
            int max = 1;
            for(int i:arr)
            {
                if(!set.contains(i - 1))
                {
                    int num = i;
                    int cnt = 1;
                    while(set.contains(num+1))
                    {
                        cnt++;
                        num++;
                    }
                    max=Math.max(max,cnt);
                }
            }
            System.out.println(max);
        }
    }

