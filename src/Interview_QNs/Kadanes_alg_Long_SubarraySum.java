package Interview_QNs;

import java.util.*;
public class Kadanes_alg_Long_SubarraySum {

    public class Main {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            int n;
            n = sc.nextInt();
            int arr[] = new int[n];
            for(int i=0;i<n;i++)
            {
                arr[i] = sc.nextInt();
            }
            int crt = arr[0], max = arr[0];
            for(int i=0;i<n;i++)
            {
                crt=Math.max(arr[i], arr[i]+crt);
                max=Math.max(crt,max);
            }
            System.out.println(max);
        }
    }
}
