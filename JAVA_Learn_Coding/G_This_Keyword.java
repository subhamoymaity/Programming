/*                //Point-1
class G_This_Keyword {
	void show() 
	{
		System.out.println(this);
	}

	public static void main(String[] args) {
		
        G_This_Keyword r=new G_This_Keyword();
		System.out.println(r);
		r.show();
	}
}
*/


/*						//Point-2
class G {
	int a;    //
	G(int a)
	{
		this.a=a;   //Here 'a' is instance variable in "this.a" 
	}
	void show() 
	{
		System.out.println(a);
	}

	public static void main(String[] args) {
		
		G r=new G(100);
		
		r.show();
	}
}
*/



/*  							//Point-3
class G_This_Keyword {
    
	G_This_Keyword()						//default constructor
	 {
		 System.out.println("Learn coding");
	 }
	
     G_This_Keyword(int a)					//parameterized constructor
	{
		this();			//call the same class default constructor
		System.out.println(a); 
	}
	
	public static void main(String[] args) {
		
		G_This_Keyword r=new G_This_Keyword(100);
		
		
	}
}
*/

										//Point-4
public class G_This_Keyword {
	
	 G_This_Keyword()						//default constructor
	 {
		this(34);
	 }
	
	G_This_Keyword(int a)					//parameterized constructor
	{
		 System.out.println(a);
	}
	
	public static void main(String[] args) {
		
		G_This_Keyword r=new G_This_Keyword();
		
	}
}

