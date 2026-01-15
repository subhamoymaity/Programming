package E_Sorting;

public class B_Selection {
   public static void printArray(int[] a,int n){
      for(int i=0;i<n;i++){
         System.out.print(a[i]+" ");
      }
      System.out.println();
   }
   public static void selectionSort(int[] a,int n){
      int temp;
      for(int i=0;i<n;i++){
         int min=i;
         for(int j=i+1;j<n;j++){
            if(a[j]<a[min]){
               min=j;
            }
         }
         temp=a[i];
         a[i]=a[min];
         a[min]=temp;
      }
   }
   public static void main(String[] args){

      int[] a={4,3,2,8,1};
      int n=a.length;
      printArray(a,n);
      selectionSort(a,n);
      printArray(a,n);
   }
}
