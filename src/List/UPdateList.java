package List;
import java.util.*;
public class UPdateList {


        public static void main(String[] args) {
            List<Integer> arr= new ArrayList<>();
            Scanner sc= new Scanner(System.in);
            int n;
            System.out.println("Enter no of elements:");
            n=sc.nextInt();
            for(int i=0;i<n;i++)
            {
                int num=sc.nextInt();
                arr.add(num);
            }
            System.out.println(arr);
            int pos,val;
            System.out.println("Enter position:");
            pos=sc.nextInt();
            System.out.println("Enter value to be replaced:");
            val=sc.nextInt();
            arr.set(pos,val);
            System.out.println(arr);
        }
    }

