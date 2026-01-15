				/* Encapsulation */

			//encapsulation=data hiding + abstract
import java.util.*;

class Bank 
{
	private double bal=5000;  //Data member (private)
	private int pwd;
	
	public void Deposite(double money) {  //member method (stay Public or not)
		
		System.out.println("Enter password");
		Scanner s=new Scanner(System.in) ;
		pwd=s.nextInt();	
		if(pwd==1234)
		{
			bal=bal+money;
			System.out.println(" Dposite money:"+money);
			System.out.println("Total balence:"+bal);
		}
		else
		{ 
			System.out.println("Incorrect password..");	
		 }
		 s.close();
	}
	public void withdraw() {
			int money;
		System.out.println("Enter password");
		Scanner s=new Scanner(System.in) ;
		pwd=s.nextInt();
		System.out.println("Enter Depositary amount..");
		money=s.nextInt();
		if(pwd==1234)
		{
			bal=bal-money;
			System.out.println(" deposite money:"+money);
			System.out.println("total balence:"+bal);
		}
		else
		{				
			System.out.println("Incorrect password..");
		}
		s.close();
	}
		
			
	public void balence() {
				
		System.out.println("Enter password");
		Scanner s=new Scanner(System.in) ;
		pwd=s.nextInt();	
		if(pwd==1234)
		{ 
			System.out.println("total balence: "+bal);
		}
		else
		{
			System.out.println("Incorrect password..");	
		}
		s.close(); //cycle will close
  	}
}

public class H_encapsulation {         //class customer

	public static void main(String[] args) {
		
		Bank b=new Bank();
		//System.out.println(b.bal);
		int ch;
		System.out.println("1. Deposite:");
		System.out.println("2. withdraw:");
		System.out.println("3. checkbalence:");
		while(true){
			System.out.println("Enter your choice...(Press '-1' to stop)");
			Scanner s2=new Scanner(System.in);
			ch=s2.nextInt();
			if(ch==-1){
				break;
			}
			switch(ch){
			case 1:b.Deposite(4000);
			  break;
			case 2:b.withdraw();
			  break;
			case 3:b.balence();
			  break;
			default:System.out.println("invalid choice..");
			}
			// s2.close();
		}
		
	}

}

