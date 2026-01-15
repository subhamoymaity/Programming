            /* Multi-level Inheritance */

class G
{
	int a,b,c;
	void add()
	{
		a=4;b=6;
		c=a+b;
		System.out.println("sum of two numbers:"+c);
	}
	void sub()
	{
		a=400;b=300;
		c=a-b;
		System.out.println("substraction of two numbers:"+c);
	}
}
class H extends G
{
	void multi()
	{
		a=4;b=9;
		c=a*b;
		System.out.println("Multiplication of two numbers:"+c);
	}
	void div()
	{
		a=40;b=2;
		c=a/b;
		System.out.println("divition of two numbers:"+c);
	}
}
class I extends H
{
	void rem()
	{
		a=19;b=9;
		c=a%b;
		System.out.println("Remender of two numbers:"+c);
	}
}
public class J_inheritance2 {

	public static void main(String[] args) {
		System.out.println("Let's see the calculalion");
		I s=new I();
		s.add(); s.sub(); s.multi(); s.div(); s.rem();
	}
}

  