/* 
import java.util.Scanner;

public class A_input {

    public static void main(String[] args) {

        double a, b, c;
        String name;
        System.out.println("Enter any two Numbers ...");
        Scanner s = new Scanner(System.in);

        a = s.nextDouble();
        b = s.nextDouble();
        name=s.nextLine(); // Consume newline character
        c = a - b;
        System.out.println("Difference of two Numbers ... " + c);
        
        System.out.println("your name is.. "+name);
        s.close();
    }
}*/

import java.util.Scanner;

public class A_input {

    public static void main(String[] args) {

        double a, b, c;
        String name;
        System.out.println("Enter any two Numbers ...");
        Scanner s = new Scanner(System.in);

        a = s.nextDouble();
        b = s.nextDouble();
        s.nextLine(); // Consume newline character
        c = a - b;
        System.out.println("Enter your name: ");
        name = s.nextLine(); // Read the name
        System.out.println("Difference of two Numbers: " + c);
        
        System.out.println("Your name is: " + name);
        s.close();
    }
}


 
