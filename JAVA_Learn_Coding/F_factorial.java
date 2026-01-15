import java.util.Scanner;
public class F_factorial {
    public static void main (String[] args){
        Scanner input=new Scanner(System.in);
        System.out.println("Welcome to Factorial genarator.");
        System.out.println("Enter your number");
        int num=input.nextInt();
        long fact=factorialItaretive(num);
        long fact1=factorialRecursively(num);
        System.out.println("printing Factorial Iteratively "+fact);
        System.out.println("Printing factoril recursively "+fact1);
        input.close();
    }

    public static long factorialItaretive(int num){
        long sum=1;
        for(int i=1;i<=num;i++){
            sum*=i;
        }
        return sum;
    }

    public static long factorialRecursively(int num){
        if(num==1){
            return 1;
        }
        return (num*(factorialRecursively(num-1)));
    }

}
