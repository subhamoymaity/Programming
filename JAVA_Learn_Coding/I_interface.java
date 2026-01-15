    /* Interface  --- is the second way to achive abstraction */

interface vehical
{
	String name="TVS";	//public + abstract + final (By default)
	int speed=100;	    //public + abstract + final
	
	void start();	//public + abstract (By default)
	void stop();	//public + abstract
	//After jdk 1.8 there (default & static) method was added under interface
	default void colour()	
	{
		System.out.println(name +" colour is red");
	}
	static void speed(){
		System.out.println("Tvs speed is "+ speed+"Km/H");
	}
}
class customer implements vehical
{
	//compulsury to write (public) as by default access modifier default 
	// and   public > default 
	@Override
	public void start()  
	{
		System.out.println("start -> insert key and press start button");
	}
	@Override
	public void stop()
	{
		System.out.println("stop -> exit key");
	}
}

public class I_interface {

	public static void main(String[] args) {

		customer c=new customer();
		c.start(); c.stop(); c.colour();
		System.out.println("Program has ended");
		vehical.speed();  //Call without object
	}
}
