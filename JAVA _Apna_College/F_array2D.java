import java.util.Scanner;

public class F_array2D {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        
        int rows =sc.nextInt();
        int colm =sc.nextInt();
        int a[][]=new int[rows][colm];
        System.out.println("Enter array elements..");
        for(int i=0;i<rows;i++){
            for(int j=0;j<colm;j++){
                a[i][j]=sc.nextInt();
            }
        }
        System.out.println("print Matrix Elements..");
        for(int i=0;i<rows;i++){
            for(int j=0;j<colm;j++){
                System.out.print(a[i][j]+"  ");
            }
            System.out.println();
        }
        sc.close();
    }
}
    

