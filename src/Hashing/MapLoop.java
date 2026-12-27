package Hashing;
import java.util.*;

public class MapLoop {


        public static void main(String[] args) {
            HashMap<Integer,String> map= new HashMap<>();
            map.put(1,"Ram");
            map.put(2,"Ravi");
            map.put(3,"Krish");
            if(map.containsKey(3))
            {
                System.out.println(map.get(3));
            }
            else
            {
                System.out.println("Not Found");
            }
            for(Map.Entry<Integer,String> i: map.entrySet())
            {
                System.out.println(i.getKey()+" "+i.getValue());
            }
        }
    }

