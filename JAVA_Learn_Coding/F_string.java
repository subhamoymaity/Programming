/*
public class F_string {
    	public static void main(String[] args) {

		String str="Subhamoy Maity";
		System.out.println("Length of string is");
		int l=str.length();
		System.out.println(l);
	}
}


public class F_string {

	public static void main(String[] args) {
		
		//String str ="subhamoy"; //lower case to upper case
		//System.out.println(str.toUpperCase());
		String str= ("SUBHAMOY MAITY");
		System.out.println(str.toLowerCase());
	}
}
*/
 
public class F_string {

	public static void main(String[] args) {
		
		String str1=("subhamoy");
        String str2=("subhamoy");
		System.out.println(str1);
        System.out.println("Are same ? "+(str1==str2));
        //comparing the value , same
		String str3=new String("subhamoy"); 
        String str4=new String("subhamoy");
		System.out.println(str3);
        System.out.println("Are same ? "+(str3==str4));
//comparing the memory location of heap, different
    }	           	
}

/* 
public class F_string {

	public static void main(String[] args) {
		
		String str1=("subhamoy");
			
		String str2=new String("subhamoy");	
		if(str1.equals(str2))				//out=Both are equal
		{		
			System.out.println("Both are equell");  //print
		}
		else {
			System.out.println("Not equell");
		}
	}
}
*/



