import java.util.Scanner;
	//Arithmetic -- operator by switch_case statement
public class C_operator1 {
														
	public static void main(String[] args) {
		int a,b,c,ch;
		System.out.println("Enter any two number ..");
		Scanner s=new Scanner(System.in);
		a=s.nextInt();
		b=s.nextInt();
		System.out.println("Enter your choice: ");	
		ch=s.nextInt();
		
		switch(ch) {
		    case 1:c=a+b;
		    System.out.println("Addition "+c);	
		    break;
		
		    case 2:c=a-b;
		    System.out.println("Subtruction "+c);	
		    break;
		
		    case 3:c=a*b;
		    System.out.println("Multiplication "+c);	
		    break;
		
		    case 4:c=a/b;
		    System.out.println("Division "+c);	
		    break;
		
		    case 5:c=a%b;
		    System.out.println("Modulo / remainder "+c);
		    break;
		
		    default:System.out.println("Invalic choice...");
		}
        s.close();
	}

}
