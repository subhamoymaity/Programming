						/* method overriding 
			it is one type of [run time polymorphism] */
class shape
{
	void draw()
	{
		System.out.println("can't say shape type");
	}
}
class square extends shape
{
	@Override
	void draw()
	{
		super.draw();
		System.out.println("Square shape");
	}
}
public class K_polymorphism2 {

	public static void main(String[] args) {
		square r=new square();
		r.draw();
	}

}
