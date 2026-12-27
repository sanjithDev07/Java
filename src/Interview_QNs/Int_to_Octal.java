package Interview_QNs;
import java.util.*;
public class Int_to_Octal {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            int n1;
            n1 = sc.nextInt();
            int bin=0,place=1;
            while(n1!=0)
            {
                bin += n1%8*place;
                place *= 10;
                n1/=8;
            }
            System.out.println(bin);
        }
    }

