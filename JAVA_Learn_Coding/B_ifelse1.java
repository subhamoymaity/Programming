import java.util.Scanner;

public class B_ifelse1 {

	public static void main(String[] args) {
		
		int pwd;
		System.out.println("Enter password...");
		Scanner s=new Scanner(System.in);
		
		pwd=s.nextInt();
		if(pwd==1234)	{
            System.out.println("Correct password: ");
			System.out.println("Name - Subhamoy Maity");
			System.out.println("Roll-cse/22/029");
			System.out.println("A student of CEMK");
			
		}
		
		else {
			System.out.println("sorry....");
            System.out.println(" You have entered Wrong password...");	
	    }
		s.close();
	}	
}

