package Interview_QNs;


import java.util.*;
public class Long_Palindrome_Subarray {

        static String fun(String str,int left,int right)
        {
            while(left>=0 && right<str.length() && str.charAt(right)==str.charAt(left))
            {
                left--;
                right++;

            }
            return str.substring(left+1,right);
        }
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            String str = sc.next();
            String res = "";
            for(int i=0;i<str.length();i++)
            {
                String odd = fun(str,i,i);
                String even = fun(str,i,i+1);
                if(res.length() < even.length())
                {
                    res = even;
                }
                else if(res.length() < odd.length())
                {
                    res = odd;
                }
            }
            System.out.println(res);
        }

}
