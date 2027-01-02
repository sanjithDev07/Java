package Arrays;
import java.util.*;
public class Rotation {
        public static void main(String[] args) {
            int arr[]={10,20,30,40,50};
            int n=arr.length;
            for(int i=0;i<n;i++)
            {
                System.out.print(arr[i]+" ");
            }
            System.out.println(" ");
            int rot=5;
            rot=rot%n;
            while(rot!=0)
            {
                int temp=arr[0];
                for(int i=0;i<n-1;i++)
                {
                    arr[i]=arr[i+1];
                }
                arr[n-1]=temp;
                rot--;
            }
            for(int i=0;i<n;i++)
            {
                System.out.print(arr[i]+" ");
            }
        }

}
