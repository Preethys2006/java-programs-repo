package array;

import java.util.Scanner;

public class matrixmultipiication {

	public static void main(String[] args) {
		Scanner sc=new Scanner (System.in);
		int arr[][]=new int[2][2];
		int arr1[][]=new int[2][2];
		int arr2[][]=new int[2][2];
		System.out.print("Enter mat 1");
		for(int i=0;i<2;i++) {
			for(int j=0;j<2;j++) {
				arr[i][j]=sc.nextInt();
				
			}
		}
		System.out.print("Enter mat 2");
		for(int i=0;i<2;i++) {
			for(int j=0;j<2;j++) {
				arr1[i][j]=sc.nextInt();
				
			}
		}
		
	
		for(int i=0;i<2;i++) {
			for(int j=0;j<2;j++) {
				arr2[i][j]=arr[i][j]*arr1[i][j];
				
			}
		}
		for(int i=0;i<2;i++) {
			for(int j=0;j<2;j++) {
				
				System.out.print(arr2[i][j]+" ");
			}
		  System.out.println();
		
		
		

	}

}


	}


