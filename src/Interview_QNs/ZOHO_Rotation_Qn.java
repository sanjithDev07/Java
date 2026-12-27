package Interview_QNs;
import java.util.*;
public class ZOHO_Rotation_Qn {

        static void left(char arr[],int n)
        {
            int rot=n;
            while(rot!=0)
            {
                char temp=arr[0];
                for(int i=0;i<arr.length-1;i++)
                {
                    arr[i]=arr[i+1];
                }
                arr[arr.length-1]=temp;
                rot--;
            }
        }
        static void right(char arr[],int n)
        {
            int rot=n;
            while(rot!=0)
            {
                char temp=arr[arr.length-1];
                for(int i=arr.length-1;i>0;i--)
                {
                    arr[i]=arr[i-1];
                }
                arr[0]=temp;
                rot--;
            }
        }

        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            String str = sc.next();
            String dir = sc.next();
            char[] c = str.toCharArray();
            String ans = "";
            for(int i=0;i<dir.length()-1;i++)
            {
                int rot;
                if(dir.charAt(i) == 'L')
                {
                    rot = dir.charAt(i-1) - '0';
                    left(c, rot);
                    ans += c[0];
                }
                else if(dir.charAt(i) == 'R')
                {
                    rot = dir.charAt(i-1) - '0';
                    right(c, rot);
                    ans += c[0];
                }
            }
            System.out.println(str.contains(ans));
        }
    }
