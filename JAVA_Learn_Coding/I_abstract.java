                /* Absttraction */

import java.util.Scanner;
abstract class ATM   //Bank
{
	public String name="Indian bank";
	public String IFSE="indianbankIBI029";
	
	 public void bankdetail() 
	 {
		System.out.println("Bank_name: "+name+"   "+"Bank ifse code: "+IFSE) ;
	 }
	 
	abstract void deposite();  //abstract method don't have any body
	abstract void withdraw();
	abstract void checkbal();
}

class bankservice extends ATM
{
	private double bal=5000;
	private int pwd;
	private double money;
	@Override
	public void deposite()
	{
		System.out.println("Enter password..");
		Scanner s=new Scanner(System.in);
		pwd=s.nextInt();
		
		if(pwd==1234) 
		{
			System.out.println("Enter Deposite amount..");
			money=s.nextDouble();
			bal=bal+money;
			System.out.println("Deposite money:"+money);
			System.out.println("total balence :"+bal);
		}
		else 
		{
			System.out.println("Incorrect password..");
		}
	}
	@Override
	public void withdraw() 
	{
		System.out.println("Enter password..");
		Scanner s=new Scanner(System.in);
		pwd=s.nextInt();
		
		if(pwd==1234) 
		{
			System.out.println("Enter withdraw amount..");
			money=s.nextDouble();
			bal=bal-money;
			System.out.println("withdraw money:"+money);
			System.out.println("total balence :"+bal);
			if(money>bal)
			{
			 System.out.println("youare not able to withdraw this amount "+money);	
			}
		}
		else 
		{
			System.out.println("Incorrect password..");
		}
    }
	@Override
	public void checkbal() 
	{
		System.out.println("Enter password..");
		Scanner s=new Scanner(System.in);
		pwd=s.nextInt();
		
		if(pwd==1234) 
		{
			System.out.println("total balence : "+bal);
		}
		else 
		{
			System.out.println("Incorrect password..");
		}
	}
}

public class I_abstract {    //class customer

	public static void main(String[] args) {
		int ch;
		bankservice b = new bankservice();
		b.bankdetail();
		Scanner s2 = new Scanner(System.in);
		while (true) {
			System.out.println("1. Deposit:");
			System.out.println("2. Withdraw:");
			System.out.println("3. Check Balance:");
			System.out.println("Enter your choice (Enter -1 to exit):");
			ch = s2.nextInt();
			if (ch == -1) {
				break;
			}
			switch (ch) {
				case 1:
					b.deposite();
					break;
				case 2:
					b.withdraw();
					break;
				case 3:
					b.checkbal();
					break;
				default:
					System.out.println("Invalid choice");
			}
		}
		s2.close(); // Close the Scanner object after the loop
	}
}	