
    //Class is a vertual part. There is not create any memory for class. We can define 
	// any common  property and behavior in this class. and object is real part by which 
	//we can access common properties and behavior 


public class G_class {       //class of a (parson)
	int age=20;
	int weight=50;				//properties
	String colour="light";
	
	void eat() {
		System.out.println("i am eating");//Vertual part or behaviours
	}								//we can access this by real part (object)
	void sleep() 
	{
	System.out.println("I am eating");	
	}
	
	public static void main(String[] args) {
		
			G_class p=new G_class(); //we need to create an object
			System.out.println("Person age... "+p.age);
			System.out.println("Person Weight... "+p.weight);           //use/show properties
            System.out.println("person shirt colour... "+p.colour);
            
            p.eat();		
            p.sleep();
	}

}


