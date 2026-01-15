
public class A_variables {
 
	   int a=10;   // instance variable  
	   static double b=20.5;  // static variable 

				
	public static void main(String[] args) {
		
		A_variables s=new A_variables();
		
			boolean c=true;  //local variable 
			
			//A_variables s=new A_variables();
			System.out.println(s.a);
			System.out.println(b);
			System.out.println(c);
			System.out.println(s.a+" "+b+" "+c);
			
	}

}