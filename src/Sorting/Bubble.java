package Sorting;
import java.util.*;
public class Bubble {


        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            int n;
            n = sc.nextInt();
            int arr[] = new int[n];
            int ind,itr;
            for(ind=0;ind<n;ind++)
            {
                arr[ind] = sc.nextInt();
            }
            for(itr=1;itr<n;itr++)
            {
                for(ind=0;ind<n-itr;ind++)
                {
                    if(arr[ind] > arr[ind+1])
                    {
                        arr[ind] = (arr[ind]+arr[ind+1]) - (arr[ind+1]=arr[ind]);
                    }
                }
            }
            System.out.println(Arrays.toString(arr));

        }

}
