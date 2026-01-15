package C_ArrayOperation;

import java.util.*;
public class B_arrayDel {
    static void display(int arr[],int n){
        for(int i=0;i<n;i++){
            System.out.println(arr[i]+"  ");
        }
        System.out.println();
    }
    static int[] deleteelement(int arr[],int size,int index){
        if(index<0 || index >= size){
            System.out.println("Invalid Index.");
        }
        for(int i=index;i<size-1;i++){
            arr[i]=arr[i+1];
        }
       // arr[size-1]=0;  // Set the last element to 0 or remove it

        return arr;
    }

    public static void main(String[] args){
        int size;
        Scanner r=new Scanner(System.in);
        System.out.println("Enter size of array..");
        size=r.nextInt();
        int []arr=new int[size];
        System.out.println("Enter array elements..");
        for(int i=0;i<size;i++){
            arr[i] = r.nextInt();
        }
        System.out.println("Enter array index to delete. ");
        int index = r.nextInt();
        arr=deleteelement(arr,size,index);
        size--;
        System.out.println("Array after deletion..");
        display(arr,size);
        r.close();
    }
}
