/* Take an array as input from user.Search for a given number x and 
print the index at which it occurs*/

import java.util.Scanner;
public class F_array1D{
    public static void main(String args[]){
        int a[]=new int[5];
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter array elements...");
        for(int i=0;i<5;i++){
            a[i]=sc.nextInt();
        }
        System.out.println("Enter the Elment (x) ");
        int x=sc.nextInt();
        for(int i=0;i<a.length;i++){  //(a.length)=size of array
            if(x==a[i]){
                System.out.println("X found at index "+i);
            }
            
        }
        sc.close();
    }
}