package Interview_QNs;

import java.util.*;
public class INT_to_BIN {


        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            int n1;
            n1 = sc.nextInt();
            int bin=0,place=1;
            while(n1!=0)
            {
                bin += n1%2*place;
                place *= 10;
                n1/=2;
            }
            System.out.println(bin);
        }
    }

