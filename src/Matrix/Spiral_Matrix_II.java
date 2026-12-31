/*

59. Spiral Matrix II
Medium
Given a positive integer n, generate an n x n matrix filled with elements
from 1 to n2 in spiral order.

Example 1:
Input: n = 3
Output: [[1,2,3],[8,9,4],[7,6,5]]

Example 2:
Input: n = 1
Output: [[1]]

Constraints:
1 <= n <= 20
 */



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
