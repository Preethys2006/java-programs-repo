package inheritance;
class  person{
	String name;
	int age;
	person(String name,int age){
		this.name=name;
		this.age=age;
	}
}

class employee1 extends person{
	int employeeid;
	double salary;
	employee1(String name,int age,int employeeid,double salary){    //constructor
	super(name,age);
	this.employeeid=employeeid;
	this.salary=salary;
	}
	
}
class manager extends employee1{
	String dept;
	manager(String name,int age,int employeeid,double salary,String dept){   //constructor)
	super(name,age,employeeid,salary);
	this.dept=dept;
	
	}	
}

public class realtime {

	public static void main(String[] args) {
		manager m=new manager("Preethy",20,215,100000.0,"cse");
		System.out.println("Name:"+m.name);
		System.out.println("Age:"+m.age);
		System.out.println("employee id:"+m.employeeid);
		System.out.println("salary:"+m.salary);
		System.out.println("department:"+m.dept);
		

	}

}
