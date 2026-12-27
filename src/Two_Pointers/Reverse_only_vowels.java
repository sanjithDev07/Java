package Two_Pointers;
import java.util.*;
public class Reverse_only_vowels {

        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            String s1 = sc.next();
            String vowel = "aeiouAEIOU";
            char[] ch = s1.toCharArray();
            int i = 0,j = ch.length-1;
            while(i<j)
            {
                if(!vowel.contains(ch[i] + ""))
                {
                    i++;
                }
                if(!vowel.contains(ch[j] + ""))
                {
                    j--;
                }
                if((vowel.contains(ch[i] + "")) && (vowel.contains(ch[j] + ""))){
                    char temp = ch[i];
                    ch[i] = ch[j];
                    ch[j] = temp;
                    i++;
                    j--;
                }
            }
            System.out.println(new String(ch));
        }

}
