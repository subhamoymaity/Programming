/* 
public class F_array1d {

	public static void main(String[] args) {
		
		int a[]= {10,20,30,40,50};
		System.out.println(a[2]);
		System.out.print(a[4]);		
	}
}
*/

// import java.util.*;

// public class F_array1D {

// 	public static void main(String[] args) {

// 		int a[]=new int [5];
// //This line declares an integer array 'a' with a size of 5.
// 		System.out.println("Enter Array element...");
// 		Scanner s=new Scanner(System.in);
// 		for(int i=0;i<5;i++) {
// 			a[i]=s.nextInt();
// 		}
// 		Arrays.sort(a);
// 		System.out.println("Sorted array elemements are	");
// 		for(int b:a) {	
// 		System.out.print(b+"    ");		
// 		}
//         s.close();	
// 	}
// }


                        /* For each loop */
public class F_array1D{
	public static void main(String[] args){
		String array[]=new String[]{"Subhamoy" ,"Rahul", "Ramen","Syan","Pratim"};
		printarray(array);
	}
	// public static void printarray(String[] array){
	// 	for(int i=0;i<array.length;i++){
	// 		System.out.println(array[i]);
	// 	}
	// }

	public static void printarray(String array[]){
		for(String name : array){
			System.out.println(name);
		}
	}

}




