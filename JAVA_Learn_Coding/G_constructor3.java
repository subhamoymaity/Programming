        /* Copy constructor Using Defaut constructor */

class D{
	int a;String b;
	D()
	{
	 a=24; b="subhamoy";
	 System.out.println(a+"  "+b);
	}
	D(D ref)   //here in "D ref" D is the class name
	{										
	  a=ref.a;
	  b=ref.b;
	  System.out.println(a+"  "+b);
	}
}

public class G_constructor3 {

	public static void main(String[] args) {
			
		D r=new D();
		D r2=new D(r);
		
	}

}

/*
 Q.   Why we use coppy constructor ?
 Ans.  The content of constructor is coppied in another condtructor 
       by the help of this "ref" variable
 */
