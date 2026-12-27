package matrix;
import java.util.*;
public class identitymatrix {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int r=sc.nextInt();
		int c=sc.nextInt();
		int arr[][]=new int[r][c];
		boolean identity=true;
		for(int i=0;i<r;i++) {
			for(int j=0;j<c;j++) {
				arr[i][j]=sc.nextInt();
			}
			
				}
		for(int i=0;i<r;i++) {
			for(int j=0;j<c;j++) {
				if(i==j && arr[i][j]!=1) {
					identity=false;
					
					
					
				}
				if(i!=j && arr[i][j]!=0) {
					identity=false;
					
				}
					
				}
			
		}
		if(identity==true) {
			System.out.println("Identity matrix");
		}else {
			System.out.println("Not Identity matrix");
		}

	}

}
