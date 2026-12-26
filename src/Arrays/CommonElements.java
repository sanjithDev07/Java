package Arrays;
import java.util.*;
public class CommonElements {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n1 = sc.nextInt();
        int[] arr = new int[n1];
        for(int i=0;i<n1;i++)
        {
            arr[i] = sc.nextInt();
        }
        int n2 = sc.nextInt();
        int[] arr1 = new int[n2];
        for(int i=0;i<n2;i++)
        {
            arr1[i] = sc.nextInt();
        }
        HashSet<Integer> set1 = new HashSet<>();
        for(int a:arr)
        {
            set1.add(a);
        }
        for(int b:arr1)
        {
            if(!set1.add(b))
            {
                System.out.print(b+" ");
            }
        }
    }


}
