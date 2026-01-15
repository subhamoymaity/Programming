                /* private constructor */

//here we can't create #another class
//we have to create object in same class & have to access if 
//still you want , use static method
// as we know static method work of can call without creating object	

import java.util.Scanner;

public class G_constructor5 {
	  int a; double b; String c;
	private G_constructor5(){						
		a=16;	
		b=34.67;
		c="subhamoy";
		System.out.println(a+"  "+b+"  "+c);
		} 
	
	static void show()        
	  {	    
	  int p; String q="maity";		     //And call in real part
       Scanner s=new Scanner(System.in);
	   System.out.println("enter any number:");      //Optional
			p=s.nextInt();
		    System.out.println(p+"  "+q);
		    s.close();
	  }
	
	
	public static void main(String[] args) {
		
		G_constructor5 r=new G_constructor5();
		show();

	}
}
