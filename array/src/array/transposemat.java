package array;
import java.util.*;

public class transposemat {
	public static void main(String[] args) {
		Scanner sc=new Scanner (System.in);
		int arr[][]=new int[2][2];

		int arr1[][]=new int[2][2];
		int arr2[][]=new int[2][2];
		for(int i=0;i<2;i++) {
			for(int j=0;j<2;j++) {
				arr[i][j]=sc.nextInt();
			}
		}
		for(int i=0;i<2;i++) {
			for(int j=0;j<2;j++) {
				arr1[j][i]=arr[i][j];
			}
		}
			for(int i=0;i<2;i++) {
			for(int j=0;j<2;j++) {
				
				System.out.print(arr1[i][j]+" ");
		}
			System.out.println();
			
}
	}
	
}
