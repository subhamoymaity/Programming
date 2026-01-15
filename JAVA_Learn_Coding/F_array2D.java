/* 
import java.util.Scanner;
public class F_array2D {
    public static void main(String[] args){
        int a[][]=new int [3][3];
        System.out.println("Enter array elements..");
        Scanner s=new Scanner(System.in);
        for(int i=0;i<3;i++){
            for(int j=0;j<3;j++){
                a[i][j]=s.nextInt();
            }
        }
        System.out.println("print Matrix Elements..");
        for(int i=0;i<3;i++){
            for(int j=0;j<3;j++){
                System.out.print(a[i][j]+"  ");
            }
            System.out.println();
        }
        s.close();
    }
}
*/

public class F_array2D {
	public static void main (String[] args){
		int arr[][]={{1,2,3,},{3,4,5},{4,5,6}};
        System.out.println("length of array is.. "+arr.length);
        int i=0;
        while(i<arr.length){
            int j=0;
            while(j<arr[i].length){
                System.out.print(arr[i][j]+" ");
                j++;
            }
            System.out.println();
            i++;
        }
	}
}
