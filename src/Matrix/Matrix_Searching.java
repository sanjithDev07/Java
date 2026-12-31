package Matrix;


import java.util.*;
public class Matrix_Searching {



        public static boolean search(int[] arr,int target){
            int low =0, high = arr.length-1, mid;
            boolean found = false;
            while(low<=high){
                mid = low+(high-low)/2;
                if(target == arr[mid]){
                    found = true;
                }
                if(target>arr[mid]){
                    low = mid+1;
                }
                else{
                    high = mid-1;
                }
            }
            return found;
        }
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);

            int N = sc.nextInt();
            int M = sc.nextInt();
            int mat[][] = new int[N][M];
            for(int i =0; i<N; i++) {
                for(int j =0; j<M; j++) {
                    mat[i][j] = sc.nextInt();
                }

            }
            int target = sc.nextInt();
            for(int i=0;i<N;i++){
                if(search(mat[i],target)){
                    System.out.printf("Found");
                    return;
                }
                System.out.print("Not Found");
            }



        }
    }

