/* 
class F     //Super class
{
	int a=100;
    F()  //Default constructor
    {

    }
}
class B extends F    //Sub class
	{
	int a=20;
	void show() {
	  System.out.println(a);
	  System.out.println(super.a);
	}	
}
class SuperKeyword {
	public static void main(String[] args) {	
		B r=new B();
		r.show();
	}
}
*/

/*

class F 
{
	void show()					//in "method" case
	{
		System.out.println("Hello viewer");
	}
}										
class B extends F
{
	
	void show() 
	{
		super.show();
		System.out.println("Hello learner");
	}	
}

class SuperKeyword {

	public static void main(String[] args) {

		B r=new B();
		r.show();
	}
}
*/
/*
class F 
{
	F()			//in " Default constructor" case
	{
		System.out.println("Hello viewer");
	}
}										
class B extends F
{
	
	B()
	{
		//super();
		System.out.println("Hello learner");
	}	
}

class SuperKeyword {

	public static void main(String[] args) {
		
		B r=new B();
		
	}
}
*/

class F 
{
	F(int a)		//in " parameterized constructor" case
	{
		System.out.println(a);
	}
}										
class B extends F
{
	
	B()
	{
		super(100);	    //it is compulsory to write itself s.k and pass value
		System.out.println("Hello learner");
	}	
}

class SuperKeyword {

	public static void main(String[] args) {
		
		B r=new B();
		
	}
}
