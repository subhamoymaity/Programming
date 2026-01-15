				
public class L_exception {//test
	
	public static void main(String[] args) {
		
		System.out.println("Main method started");
		int a=10,b=0,c;
		try 
		{
			c=a/b;
			System.out.println(c);
		}
		catch(Exception e) //e=reference variable
		{
			System.out.println(e);
			System.out.println("cannot divide by zero");
		}
		
		
		System.out.println("Main method ended");
	}
}