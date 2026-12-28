package String2;

public class countmorethanfivech {

	public static void main(String[] args) {
		String arr[] = {"apple", "banana", "orange", "apple", "madam"};
		int count=0;
		
		for(int i=0;i<arr.length;i++) {
			
			
			if(arr[i].length()>5) {
				count++;
			}
			
		}
		System.out.println(count);

		
	}



	}


