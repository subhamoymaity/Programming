                /* Hierarchical Inhetitance */

class ab
{
	void input()
	{
		System.out.println("Enter your name: ");
	}
}
class bc extends ab
{
	void show()
	{	
	System.out.println("My name is Ankit:");
	}
}
class ac extends ab
{
	void show()
	{	
	System.out.println("My name is Ankit:");
	}
}
public class J_inheritance4 {

	public static void main(String[] args) {
		bc r=new bc();
		ac r1=new ac();
		r.input();  r.show();
		r1.input(); r1.show();
	}
}

   