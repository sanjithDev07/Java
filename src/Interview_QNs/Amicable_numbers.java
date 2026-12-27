package Interview_QNs;
import java.util.*;
public class Amicable_numbers {
    public static int sumOfDivisors(int n1){
        int sum =0 ;
        for(int i=1;i<n1;i++){
            if(n1%i==0){
                sum+=i;
            }
        }
        return sum;
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int N1 = sc.nextInt();
        int N2 = sc.nextInt();
        int sum1 = sumOfDivisors(N1);
        int sum2 = sumOfDivisors(N2);

        if (sum1 == N2 && sum2 == N1) {
            System.out.println("Amicable Numbers");
        } else {
            System.out.println("Not Amicable Numbers");
        }

    }
}
