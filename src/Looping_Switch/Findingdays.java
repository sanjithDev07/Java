package Looping_Switch;

import java.util.*;
public class Findingdays {


        public static void main(String[] args) {
            Scanner sc=new Scanner(System.in);
            int date,month,year,days=0,itr;
            date=sc.nextInt();
            month=sc.nextInt();
            year=sc.nextInt();
            for(itr=1900;itr<year;itr++)
            {
                if(itr%4==0 && itr%100!=0 || itr%400==0)
                {
                    days+=366;
                }
                else{
                    days+=365;
                }
            }
            for(itr=1;itr<month;itr++)
            {
                if(itr==1 || itr==3 || itr==5 || itr==7 || itr==8 || itr==10 || itr==12)
                {
                    days+=31;
                }
                else if(itr==4 || itr==6 || itr==9 || itr==11)
                {
                    days+=30;
                }
                else
                {
                    if(year%4==0 && year%100!=0 || year%400==0)
                    {
                        days+=29;
                    }
                    else{
                        days+=28;
                    }
                }
            }
            days+=date;
            days%=7;
            if(days==0)
            {
                System.out.println("Sunday");
            }
            else if(days==1)
            {
                System.out.println("Monday");
            }
            else if(days==2)
            {
                System.out.println("Tuesday");
            }
            else if(days==3)
            {
                System.out.println("Wednessday");
            }
            else if(days==4)
            {
                System.out.println("Thursday");
            }
            else if(days==5)
            {
                System.out.println("Friday");
            }
            else
            {
                System.out.println("Saturday");
            }

        }

    }

