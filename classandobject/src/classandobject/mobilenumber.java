package classandobject;
class mobile{
	private String brand;
	private String model;
	private int price;
	
	public void setbrand(String brand ) {
		this.brand=brand;
	}
	public String getbrand() {
		return brand;
	}
	public void setmodel(String model) {
		this.model=model;
	}
	public String getmodel() {
		return model;
	}
	public void setprice(int price) {
		this.price=price;
	}
	public int getprice() {
		return price;
		
	}
	
}

public class mobilenumber {

	public static void main(String[] args) {
		mobile m=new mobile();
		m.setbrand("Vivo t3 Lite");
		m.setmodel("de3fr");
		m.setprice(50000);
		System.out.println("Brand:"+ m.getbrand());
		System.out.println("Model:"+ m.getmodel());
		System.out.println("Price:"+ m.getprice());
		

	}

}
