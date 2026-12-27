package matrix;
import java.util.*;
public class diagnolmatrix {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int r=sc.nextInt();
		int c=sc.nextInt();
		int arr[][]=new int[r][c];
		boolean identity=false;
		for(int i=0;i<r;i++) {
			for(int j=0;j<c;j++) {
				arr[i][j]=sc.nextInt();
			}
			
				}
		for(int i=0;i<r;i++) {
			for(int j=0;j<c;j++) {
				if(i==j && arr[i][j]!=0) {
					identity=true;
					
					
					
				}
				if(i!=j && arr[i][j]==0) {
					identity=true;
					
				}
					
				}
			
		}
		if(identity==true) {
			System.out.println("Diagnol matrix");
		}else {
			System.out.println("Diagnol matrix");
		}

	}


	}


