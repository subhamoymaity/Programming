package E_Sorting;

public class C_Insertion {
   public static void printArray(int[] a,int n){
      for (int i=0;i<n;i++){
         System.out.print(a[i]+" ");
      }
      System.out.println();
   }

//   public static void insertionSort(int []a,int n){
//      for(int i=1;i<=n-1;i++){
//         int key=a[i];
//         int j=i-1;
//         while(j>=0 && a[j]>key){
//            a[j+1]=a[j];
//            j--;
//         }
//         a[j+1]=key;
//      }
//   }

   public static void insertionSort(int[] a,int n){

      for(int i=1;i<=n-1;i++){
         int key=a[i];
         int j;
         for(j=i-1;j>=0  && a[j]>key;j--){
            a[j+1]=a[j];
         }
         a[j+1]=key;
      }
   }

   public static void main(String[] args){
      int [] a={6, 3, 2 ,1};
      int n=a.length;
      printArray(a,n);
      insertionSort(a,n);
      printArray(a,n);
   }
}
