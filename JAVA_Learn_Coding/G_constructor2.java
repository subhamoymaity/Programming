                /* parameterized constructor */

class C{
	int x,y;
	C(int a,int b)  //parameterized constructor
	{
		x=a;y=b;
	}
    //parameterized constructor (only primitive data type can pass)
	C(int a,String b)  
	{
		System.out.println(a+"  "+b);
	}
	void show() 
	{
		System.out.println(x+"  "+y);
	}
}

public class G_constructor2 {

	public static void main(String[] args) {
		 	
		C r=new C(100,200);
		r.show();
		C ref=new C(23,"subhamoy");
		
	}
}
