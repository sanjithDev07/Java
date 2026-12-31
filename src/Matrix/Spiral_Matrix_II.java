package Matrix;
import java.util.*;
import java.util.Arrays;
public class Spiral_Matrix_II {


        public static int[][] generateMatrix(int n) {
            int[][] matrix = new int[n][n];

            int top = 0;
            int bottom = n - 1;
            int left = 0;
            int right = n - 1;

            int num = 1;

            while (top <= bottom && left <= right) {
                for (int col = left; col <= right; col++) {
                    matrix[top][col] = num++;
                }
                top++;

                for (int row = top; row <= bottom; row++) {
                    matrix[row][right] = num++;
                }
                right--;

                if (top <= bottom) {
                    for (int col = right; col >= left; col--) {
                        matrix[bottom][col] = num++;
                    }
                    bottom--;
                }

                if (left <= right) {
                    for (int row = bottom; row >= top; row--) {
                        matrix[row][left] = num++;
                    }
                    left++;
                }
            }

            return matrix;
        }

    public static void main(String[] args) {
        int n = 3;
        int[][] result = generateMatrix(n);

        for (int[] row : result) {
            System.out.println(Arrays.toString(row));
        }
    }
    }
