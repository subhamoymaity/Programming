package B_Recursion;

public class BinarySearch {
   public static int bs(int []arr,int lb,int ub,int item){
      int mid=(lb+ub)/2;
      if(lb>ub){
         return 0;
      }

      else {
         if(arr[mid]==item){
            return 1;
         }
         else if(item>arr[mid]){
            return bs(arr,mid+1,ub,item);
         }
         else {
            return bs(arr,lb,mid-1,item);
         }
      }
   }
   public static void main(String [] args){
      int[] arr={1,2,3,4,5,6};
      int size=arr.length;
      int f=0;
     f=bs(arr,0,size-1,6);
     if(f==1){
        System.out.println("Item found");
     }
     else{
        System.out.println("Item not found");
     }
   }
}
