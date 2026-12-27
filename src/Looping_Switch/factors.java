package Looping_Switch;
import java.util.*;
public class factors {

        public static void main(String[] args) {
            int num;
            Scanner sc=new Scanner(System.in);
            num=sc.nextInt();
            for(int m=1;m<=num;m++)
            {
                if(num%m==0)
                {
                    System.out.print(m+" ");
                }
            }
        }

    }
