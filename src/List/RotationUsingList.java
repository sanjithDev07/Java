//array rotaion using built in functions

package List;
import java.util.*;
public class RotationUsingList {

        public static void main(String[] args) {
            List<Integer> arr= new ArrayList<>();
            Scanner sc= new Scanner(System.in);
            int n;
            System.out.println("Enter no of elements:");
            n=sc.nextInt();
            int result[] =  new int[n];
            for(int i=0;i<n;i++)
            {
                int num=sc.nextInt();
                arr.add(num);
            }

            arr.add(arr.remove(0));
            System.out.println(arr);

        }
    }

