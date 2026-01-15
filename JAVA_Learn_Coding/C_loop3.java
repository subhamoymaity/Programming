import java.util.Scanner;
public class C_loop3 {

	public static void main(String[] args) {
		int num;
		System.out.println("Enter any nukmber ..");
		Scanner s=new Scanner(System.in);					
		
		num=s.nextInt();
		do {
			System.out.print(num+"   ");
			++num;
		}
		while(num<=10);		//in spite of being false condition at least run one time 
        s.close();
	}
}
