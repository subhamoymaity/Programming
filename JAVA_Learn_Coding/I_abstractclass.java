
abstract class animal
{
	void legs()
	{
		System.out.println("The animal has 4 legs");	
	}
	abstract void sound();
	abstract void eat();
}
class dog extends animal
{
	@Override
	void sound()
	{
		System.out.println("Bow.. Bow..");
	}
	@Override
	void eat()
	{
		System.out.println("Dog eats meat..");
	}
}
class cow extends animal
{
	@Override
	void sound()
	{
		System.out.println("Ooo.. Ooo..");
	}
	@Override
	void eat()
	{
		System.out.println("cow eat grass..");
	}
}

public class I_abstractclass {

	public static void main(String[] args) {
		
		dog d=new dog();
		cow c=new cow();
		
		d.sound(); d.eat(); d.legs();
		c.sound(); c.eat(); c.legs();
	}

}

