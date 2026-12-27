package Hashing;
import java.util.*;
public class Toppers {


        public static void main(String[] args) {
            HashMap<String,Integer> map= new HashMap<>();
            map.put("Ram",80);
            map.put("Ravi",67);
            map.put("Krish",76);
            map.put("Rahul",80);
            map.put("Arya",62);
            for(Map.Entry<String,Integer> i: map.entrySet())
            {
                if(i.getValue()>75)
                {
                    System.out.println(i.getKey()+" "+i.getValue());
                }
            }
        }
    }

