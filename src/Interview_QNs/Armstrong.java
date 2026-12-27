package Interview_QNs;
import java.util.*;
public class Armstrong {

        static int nodigits(int num)
        {
            int cnt = 0;
            while(num!=0)
            {
                cnt++;
                num = num/10;
            }
            return cnt;
        }
        static int arrmstrong(int num,int digit)
        {
            int sum = 0;
            while(num!=0)
            {
                int rem = num%10;
                int fact = 1;
                for(int i=1;i<=digit;i++)
                {
                    fact = fact*rem;
                }
                sum+=fact;
                num/=10;
            }
            return sum;
        }
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            int n1;
            n1 = sc.nextInt();
            int[] arr = new int[n1];
            for(int i=0;i<n1;i++)
            {
                arr[i] = sc.nextInt();
            }
            int c=0;
            for(int i=0;i<n1;i++)
            {
                int d=nodigits(arr[i]);
                int num=arrmstrong(arr[i], d);
                if(num==arr[i])
                {
                    c++;
                }
            }
            System.out.println(c);
        }
    }
