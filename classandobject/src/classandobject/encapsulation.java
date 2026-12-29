package classandobject;
import java.util.*;
class BankAccount {
	private double balance;
	public double getbalance(){
		return balance;
	}
	public void deposite(double amount) {
		if (amount>0) {
			balance =balance+amount;
			System.out.println("Amount Deposited");
		}else {
			System.out.println("Invalid");
		}
}
	public void withdraw(double amount) {
		if(amount>0 && amount<=balance) {
			balance = balance-amount;    
			System.out.println("Withddraw Successfull");
			
		}else {
			System.out.println("Insufficient Balance");
		}
	}
}
public class encapsulation {

	public static void main(String[] args) {
	    BankAccount b=new BankAccount();
	    b.deposite(10000);
	    b.withdraw(2000);
	    System.out.println(b.getbalance());

	}

}
