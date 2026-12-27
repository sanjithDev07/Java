package Interview_QNs;
import java.util.*;
public class Sum_of_digit_9 {


        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            int n,sum;
            n = sc.nextInt();
            if(n%9 == 0)
            {
                System.out.println("9");
            }
            else
            {
                n = sc.nextInt();
                sum = n%9;
                System.out.println(sum);
            }
        }
    }

