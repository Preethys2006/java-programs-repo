
package matrix;

import java.util.*;

public class sumofboundryelements {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int r = sc.nextInt();
        int c = sc.nextInt();

        int arr[][] = new int[r][c];

        // Read matrix elements
        for (int i = 0; i < r; i++) {
            for (int j = 0; j < c; j++) {
                arr[i][j] = sc.nextInt();
            }
        }

        int sum = 0;

        // Calculate boundary sum
        for (int i = 0; i < r; i++) {
            for (int j = 0; j < c; j++) {

                if (i == 0 || j == 0 || i == r-1 || j == c-1) {
                    sum = sum + arr[i][j];
                }
            }
        }

        System.out.println(sum);
        sc.close();
    }
}
