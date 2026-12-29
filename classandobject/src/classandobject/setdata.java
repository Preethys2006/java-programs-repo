package classandobject;
class Student{
	private int rollno;
	private String name;
	public void setdata(int r,String n) {
		rollno=r;
		name=n;
		
	}
	public void display() {
		System.out.println("Roll no:"+rollno);
		System.out.println("name:"+ name);
	}
}
public class setdata {

	public static void main(String[] args) {
		Student s=new Student();
		s.setdata(001,"sri");
		s.display();

	}

}
