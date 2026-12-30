package inheritance;
class dad{
	int money=2000;
	void showmoney() {
		System.out.println("dad has rupees:"+money);
		
	}
}
class son extends dad{
	void usemoney() {
		System.out.println("Son is using the money");
	}
}

public class singleinheritance1 {

	public static void main(String[] args) {
		son s=new son();
		s.showmoney();
		s.usemoney();
		
		

	}

}
