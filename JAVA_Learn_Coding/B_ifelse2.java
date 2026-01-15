import java.util.Scanner;
public class B_ifelse2 {

	public static void main(String[] args) {
		
		int marks;
		System.out.println("Enter any marks.");
		Scanner s=new Scanner(System.in);
		marks=s.nextInt();
		if(marks>=75 && marks<=100) {
			System.out.println("First division..");
		}
		
		else if(marks>=45 && marks<75) {
			System.out.println("Second division..");
		}
		else if(marks>=30 && marks<45) {
			System.out.println("Third division..");
		}
		else{
			System.out.println("fail..");
        }
        s.close();
	}
}

