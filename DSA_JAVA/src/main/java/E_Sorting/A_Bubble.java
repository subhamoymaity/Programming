package E_Sorting;

public class A_Bubble {
 public static void printArray(int[] a,int n){
    for(int i=0;i<n;i++){
       System.out.print(a[i]+" ");
    }
    System.out.println();
 }
public static void bubbleSort(int[] a,int n){
    boolean flag =true;
    for(int i=0;i<n-1;i++){
       for(int j=0;j<n-1-i;j++){
          if(a[j]>a[j+1]){
             int temp=a[j];
             a[j]=a[j+1];
             a[j+1]=temp;
             flag=false;
          }
       }
    }
    if(flag){
       System.out.println("Array is already sorted ..");
    }
}
   public static void main(String [] args){
      int []a={1,5,7,3,9};
      int n=a.length;
      printArray(a,n);
      bubbleSort(a,n);
      printArray(a,n);
   }
}
