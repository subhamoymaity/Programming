            /* Default constructor */  

class A
	{
		int a;String b ;boolean c;
	 /* A()   //Default constructor
		{
			a=100; b="subhamoy"; c=true;
		} */
		void Disp()
	    {
			System.out.println(a+"  "+b+"  "+c);
	    }
	}
	class G_constructor1
	{
		public static void main(String[] args) {
		A r=new A()	; //new=create object ; 
//  ()=default constructor . 
//  Object of class A is initialized by the constructor
//  the object that is created is initialized in the reference 
//  variable 'r' by the help of "A()" this constructor 
		r.Disp(); 
	}					     
}
