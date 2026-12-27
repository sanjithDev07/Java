package List;

import java.util.*;
public class RemoveElementsInList {


        public static void main(String[] args) {
            List<Integer> arr= new ArrayList<>();
            Scanner sc= new Scanner(System.in);
            int n;
            System.out.println("Enter no of elements:");
            n=sc.nextInt();
            for(int i=0;i<n;i++)
            {
                int num=sc.nextInt();
                arr.add(num);
            }
            System.out.println(arr);
            int pos,val;
            System.out.println("Enter position:");
            pos=sc.nextInt();
            if(pos>=0 && pos<arr.size())
            {
                arr.remove(pos);
            }
            else
            {
                System.out.println("Out of the array position");
            }
            System.out.println(arr);
            System.out.println("Enter value to be deleted:");
            val=sc.nextInt();
            Iterator<Integer> itr=arr.iterator();
            while(itr.hasNext())
            {
                int num=itr.next();
                if(num==val)
                {
                    itr.remove();
                    System.out.println(arr);
                    return;
                }
            }
            System.out.println("Element not found");
        }
    }
