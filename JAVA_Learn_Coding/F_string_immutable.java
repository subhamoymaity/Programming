/* 
public class F_string_immutable {

	public static void main(String[] args) {
		
		String str="Subhamoy";   //immutable(can't change)
		//str.concat("Maity");
		System.out.println(str);
  
	}
}
*/
/* 
public class F_string_immutable {

	public static void main(String[] args) {
		
		String str="Subhamoy";  //immutable(can't change)
		String str1="Subhamoy";
		str1.concat("Maity");
		System.out.println(str1);
  
	}
}
*/


 
public class F_string_immutable {

	public static void main(String[] args) {
		
		String str="Subhamoy ";
		String str2=str.concat("Maity");
		System.out.println(str2);
		System.out.println(str);
  
	}
}


