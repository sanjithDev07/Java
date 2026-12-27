package Two_Pointers;
import java.util.*;
public class Valid_Triangle {

        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            int n = sc.nextInt();
            int[] arr = new int[n];
            for(int i=0;i<n;i++)
            {
                arr[i] = sc.nextInt();
            }
            Arrays.sort(arr);
            int cnt = 0;
            for(int i=n-1;i>=2;i--)
            {
                int left=0,right=i-1;
                while(left<right)
                {
                    if(arr[left] + arr[right] > arr[i])
                    {
                        cnt +=right-left;
                        right--;
                    }
                    else {
                        left++;
                    }
                }
            }
            System.out.println(cnt);
        }

}
