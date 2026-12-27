package Hashing;
import java.util.*;
public class MininMap {

        public static void main(String[] args) {
            HashMap<String,Integer> map= new HashMap<>();
            map.put("Ram",85);
            map.put("Ravi",67);
            map.put("Krish",76);
            map.put("Rahul",80);
            map.put("Arya",62);
            int low=Integer.MAX_VALUE;
            String name=" ";
            for(Map.Entry<String,Integer> i: map.entrySet())
            {
                if(i.getValue()<low)
                {
                    low=i.getValue();
                    name=i.getKey();
                }
            }
            System.out.println(name+" "+low);
        }
    }

