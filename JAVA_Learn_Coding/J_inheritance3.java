                /* multiple inheritance */
/*             
class J 
{
	void show();    //(abstract +public) method 
}
class K
{
	void show();	 
}
class Multiple implements J,K
{
    //call only one (show method) as in upper both rewuerment of show() are same
    //it means (work-> same) but method of process is different

	void show() 
	{
		System.out.println("Interface A");
	}
}
public class J_inheritance3 {

	public static void main(String[] args) {
		Multiple m=new Multiple();
		m.show();  		
	}
}
*/


interface J 
{
	void show();  
}
interface K
{
	void disp();	 
}
class Multiple implements J,K
{
	public void show() 
	{
		System.out.println("Interface A");
	}
	public void disp()     //For other method
	{
		System.out.println("Interface B");
	}
}
public class J_inheritance3 {

	public static void main(String[] args) {
		Multiple m=new Multiple();
		m.show(); m.disp();  		//we have to call all method
	}
}