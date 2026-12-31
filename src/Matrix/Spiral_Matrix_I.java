
//Leetcode - 54
/*
Given an m x n matrix, return all elements of the matrix in spiral order

Input: matrix = [[1,2,3],[4,5,6],[7,8,9]]
Output: [1,2,3,6,9,8,7,4,5]
 */
package Matrix;
import java.util.*;
public class Spiral_Matrix_I {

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
            int left = 0;
            int right = M-1;
            int top = 0;
            int bottom = N-1;
            while(left<=right && top<=bottom) {
                for(int i=left; i<=right; i++)
                    System.out.print(mat[top][i]+" ");
                top++;
                for(int i = top; i<=bottom; i++)
                    System.out.print(mat[i][right]+" ");
                right--;
                if(top<=bottom) {
                    for(int i = right;left<=i; i--) 
                        System.out.print(mat[bottom][i]+" ");
                    bottom--;
                }
                if(left<=right) {

                    for(int i = bottom; top<=i; i--)
                        System.out.print(mat[i][left]+" ");
                    left++;

                }
            }

        }
    }

