package Matrix;
import java.util.*;
public class MAX_in_Each_row {

        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);

            int N = sc.nextInt();
            int M = sc.nextInt();
            int matrix[][] = new int[N][M];
            for(int i =0;i<N;i++){
                for(int j =0;j<M;j++){
                    matrix[i][j] = sc.nextInt();
                }

            }


            for(int i=0;i<N;i++){
                int max = Integer.MIN_VALUE;
                for(int j =0 ;j<M;j++){
                    if(matrix[i][j]>max){
                        max = matrix[i][j];
                    }

                }
                System.out.println(max);
            }
        }
    }

