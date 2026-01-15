import java.util.Scanner;
public class C_loop2 {
    public static void main (String[]args){
        int num;
        Scanner s=new Scanner(System.in);
        System.out.println("Enter a Number:- ");
        num=s.nextInt();
        while(num>0){
            if(num%2==0){
                System.out.println("Even Number.");
                break;
            }
            else{
                System.out.println("Odd number.");
                break;
            }
        }
         s.close();
    }
}

