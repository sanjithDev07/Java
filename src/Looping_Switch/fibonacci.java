package Looping_Switch;
import java.util.Scanner;
public class fibonacci {


        public static void main(String[] args) {
            int num;
            int num1=0;
            int num2=1;
            int add;
            Scanner sc=new Scanner(System.in);
            num=sc.nextInt();
            for(int i=0;i<num;i++)
            {
                System.out.print(num1+" ");
                add=num1+num2;
                num1=num2;
                num2=add;
            }
        }
    }

