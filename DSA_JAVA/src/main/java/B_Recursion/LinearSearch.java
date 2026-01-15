package B_Recursion;

public class LinearSearch {
   public static int ls(int[] arr,int lb,int ub,int item){
      if(lb>ub){
         return 0;
      }
      else {
         if(item==arr[lb]){
            return 1;
         }
         else {
            return ls(arr,lb+1,ub,item);
         }
      }
   }
   public static void main(String[] args){
      int []arr={1,2,3,4,5};
      int size=arr.length;
      System.out.println("Size of array is "+size);
      int f=0;
      f=ls(arr,0,size-1,3);
      if(f==1){
         System.out.println("Item found");
      }else {
         System.out.println("Item Not found ");
      }
   }
}
