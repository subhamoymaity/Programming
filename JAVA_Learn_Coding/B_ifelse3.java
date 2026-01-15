import java.util.Scanner;
public class B_ifelse3{
    public static void main(String[] args) {
        
        Scanner s=new Scanner(System.in);
        System.out.println("Enter the NUmbers..");
        int num1=s.nextInt();
        int num2=s.nextInt();
        int num3=s.nextInt();
		//int num1=206,num2=106,num3=30;
		System.out.println("Find maximum number..");
		if(num1>num2) {
			if(num1>num3) {
				System.out.println("maximum number: "+num1);
			}
			else {
				System.out.println("maximum number: "+num3);
			} 
		}
		else {
			if(num2>num3) {
				System.out.println("maximum number: "+num2);
			}
			else {
				System.out.println("maximum number: "+num3);
			}
            s.close();
		}	
	}
}
