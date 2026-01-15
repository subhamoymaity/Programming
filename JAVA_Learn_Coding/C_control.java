
//                 Break
import java.util.Scanner;
public class C_control {
	public static void main(String[] args) {
								
		int num;
	System.out.println("enter any number ..");
	Scanner s=new Scanner(System.in);
	num=s.nextInt();
	
	for(int i=1;i<=10;i++) {
		if(i==5)
			break;                                   
			System.out.println(num*i);
			
        }
		s.close();
	}
}

		
							// continue
/* 
import java.util.Scanner;
public class C_control{
			public static void main(String[] args) {
    int num;
    System.out.println("enter any number ..");
    Scanner s=new Scanner(System.in);
    num=s.nextInt();

    for(int i=1;i<=10;i++) {
        if(i==5)
	        continue;        //skip           
        System.out.print(num*i+"   ");
    }
	s.close();
  }
}
*/
		

