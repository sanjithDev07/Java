package Strings;
import java.util.*;
public class Longest_prefix {


        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            String[] str = {"flower","flow","flight"};
            String prefix = str[0];
            for(int i=1;i<3;i++)
            {
                while(!str[i].startsWith(prefix))
                {
                    prefix = prefix.substring(0,prefix.length()-1);
                    if(prefix.isEmpty())
                    {
                        break;
                    }
                }
            }
            System.out.println(prefix);
        }
    }
