
						/* simple inheritance */

class student
{
    int roll,marks;   
	String name;
    
     void input()
	{
		System.out.println("Enter roll name and marks");
	}
}
class ankit extends student
{
	void disp()
	{
	roll=2;name="ankit";marks=89;
	System.out.println(roll+"  "+name+"  "+marks);
	}
}
public class J_inheritance1 {

	public static void main(String[] args) {
		ankit a=new ankit();
		a.input();
		a.disp();
	}
}
     
 /*  private int roll,marks;   //here we can't inherit private 
	private String name;
	private void input()
	{
		System.out.println("Enter roll name and marks");
	}
                            but
	
	protected int roll,marks;   //here we can inherit private 
	protected String name;			////for extends case				
	protected void input()
	{
		System.out.println("Enter roll name and marks");
	}
    // (Protected) is specily built for Inheritance
	
*/

  