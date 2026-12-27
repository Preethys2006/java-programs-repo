
package matrix;

import java.util.*;

public class interchangefirstandlastcolumn {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int r = sc.nextInt();
        int c = sc.nextInt();

        int arr[][] = new int[r][c];
        int temp = 0;

        // Input matrix
        for (int i = 0; i < r; i++) {
            for (int j = 0; j < c; j++) {
                arr[i][j] = sc.nextInt();
            }
        }

        // Interchange first and last column
        for (int i = 0; i < r; i++) {
            temp = arr[i][0];
            arr[i][0] = arr[i][c-1];
            arr[i][c-1] = temp;
        }

        // Print matrix
        for (int i = 0; i < r; i++) {
            for (int j = 0; j < c; j++) {
                System.out.print(arr[i][j] + " ");
            }
            System.out.println();
        }

        sc.close();
    }
}
