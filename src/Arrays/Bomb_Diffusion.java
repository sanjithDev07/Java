package Arrays;
import java.util.*;
public class Bomb_Diffusion {


    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n;
        n = sc.nextInt();
        int ind,key,itr;
        int bomb[] = new int[n];
        int diff[] = new int[n];
        for(ind = 0; ind < n ; ind++)
        {
            bomb[ind] = sc.nextInt();
        }
        key = sc.nextInt();
        if(key > 0)
        {
            for(ind = 0; ind < n; ind++)
            {
                for(itr = 1;itr <= key; itr++)
                {
                    int index = (ind + itr) % n;
                    diff[ind] = diff[ind] + bomb[index];
                }
            }
        }
        else if(key < 0)
        {
            key = Math.abs(key);
            for(ind = n-1; ind >= 0; ind--)
            {
                for(itr = 1; itr <= key;itr++)
                {
                    int index = ind - itr;
                    if(index < 0)
                    {
                        index = n + index;
                    }
                    diff[ind] = diff[ind] + bomb[index];
                }
            }
        }
        for(ind = 0;ind < n;ind++)
        {
            System.out.print(diff[ind]+" ");
        }
    }



}

