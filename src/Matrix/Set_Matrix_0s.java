package Matrix;
import java.util.*;

public class Set_Matrix_0s {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int R = sc.nextInt();
        int C = sc.nextInt();
        int mat[][] = new int[R][C];
        for(int i =0; i<R; i++) {
            for(int j =0; j<C; j++) {
                mat[i][j] = sc.nextInt();
            }
        }
        boolean firstRow = false;
        boolean firstCol = false;

        for(int i = 0;i<C;i++){
            if(mat[0][i] == 0)
                firstRow = true;
        }

        for(int i = 0;i<R;i++){
            if(mat[i][0] == 0)
                firstCol = true;
        }
        for(int i =1;i<R;i++){
            for(int j= 1;j<C;j++){
                if(mat[i][j] == 0) {
                    mat[0][i] = 0;
                    mat[j][0] = 0;
                }
            }
        }
        for(int i =1;i<R;i++){
            for(int j= 1;j<C;j++){
                if(mat[0][j] == 0 || mat[0][i] == 0)
                    mat[i][j] = 0;
            }
        }
        if(firstRow){
            for(int i =0;i<C;i++)
                mat[0][i] =0;
        }
        if(firstCol){
            for(int i =0;i<R;i++)
                mat[i][0] =0;
        }

        for(int i =0;i<R;i++){
            for(int j =0;j<C;j++){
                System.out.print(mat[i][j]+" ");
            }
            System.out.println();
        }


    }

}
