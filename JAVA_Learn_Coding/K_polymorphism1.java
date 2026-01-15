
                           /* method overloading 
                 it is one type of [compile time polymorphism] */
class L
{
	int add()		//we can keep change or same return type
	{
		int a=10,b=34,c;
		c=a+b;
		return c;
	}
	
	void add(int x,int y)
	{
		int c;
		c=x+y;
		System.out.println(c);
	}
	
	void add(int x,double y)
	{	
		 double c=x+y;
		System.out.println(c);
	}
}
public class K_polymorphism1 {

	public static void main(String[] args) {
		L r=new L();
		int add=r.add(); 
		System.out.println(add);
		
		r.add(19,34);  r.add(19,34.45);
	}

}
