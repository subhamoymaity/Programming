package D_Searching;

import java.util.Scanner;

public class Lenearsearch {

   public static void lenear(int size,int []arr,int item){
      int f=0;int i = 0;
      while (i<size){
         if(arr[i]==item){
            break;
         }
         i++;
      }
      if(f==1){
         System.out.println("item "+item+" found in index"+ i);
      }
   }

   public static void main(String[]args){
      int size;int f=0;int item;
      Scanner r =new Scanner(System.in);
      System.out.println("Enter the size of array");
      size=r.nextInt();
      int []arr=new int[size];
      System.out.println("Enter the array Elements ");
      for(int i=0;i<size;i++){
        arr[i]=r.nextInt();
      }
      System.out.println("Element theat have to search ");
      item=r.nextInt();
      lenear(size,arr,item);
   }

}
