package E_Sorting;

public class D_quick {
   public static void printArray(int[] a,int n){
      for(int i=0;i<n;i++){
         System.out.print(a[i]+" ");
      }
      System.out.println();
   }
   public static int partition(int[] a,int low,int high){
      int temp;
      int pivot=a[low];

      int i=low+1;
      int j=high;
//      while (i < j) {
//         while (i <= high && a[i] <= pivot) {
//            i++;
//         }
//         while (j >= low && a[j] > pivot) {
//            j--;
//         }
//         if (i < j) {
//            int temp = a[i];
//            a[i] = a[j];
//            a[j] = temp;
//         }
//      }
      do{
         while(i<=high && a[i]<=pivot){
            i++;
         }
         while (j>=low && a[j]>pivot){
            j--;
         }
         if(i<j){
            temp=a[i];
            a[i]=a[j];
            a[j]=temp;
         }
      } while (i<j);
      // not - while (i<=j);  otherwise, it may swap unnecessarily once more when i == j.
      temp=a[j];
      a[j]=a[low];
      a[low]=temp;
      return j;
   }
   public static void quickSort(int[]a,int low,int high) {
      int p; //p= partitionIndex;
      if (low < high) {
         p = partition(a, low, high);
         quickSort(a, low, p - 1);
         quickSort(a, p + 1, high);
      }
   }
   public static void main(String [] args){
      int[] a={2,1,3,9,4,4,8,7,5,6};
      int n=a.length;
      printArray(a,n);
      quickSort(a,0,n-1);
      printArray(a,n);
   }
}
