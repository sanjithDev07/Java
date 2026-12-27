package Looping_Switch;
import java.util.*;
public class prime {



        public static void main(String[] args) {
            int num;
            Scanner sc=new Scanner(System.in);
            num=sc.nextInt();
            for(int i=2;i<num;i++)
            {
                int count=0;
                for(int m=1;m<=i;m++)
                {
                    if(i%m==0)
                    {
                        count++;
                    }
                }
                if(count==2)
                {
                    System.out.print(i+" ");
                }
            }
        }

    }

