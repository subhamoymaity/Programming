package C_ArrayOperation;

public class A_arrayInsert{
    public static void display(int[] arr, int size) {
        for (int i = 0; i < size; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }

    public static int insertion(int[] arr, int size, int capasity, int index, int element) {
        if (size >= capasity) {
            return -1;
        }
        for (int i = size - 1; i >= index; i--) {
            arr[i + 1] = arr[i];
        }
        // for (int i = size; i > index; i--) {  //Element -> right shift
        //     array[i] = array[i - 1];
        // }
        arr[index] = element;
        return  1;
    }

    public static void main (String[] args){
        int []arr=new int [100];
        arr[0]=1;
        arr[1]=2;
        arr[2]=4;
        arr[3]=5;
        int size = 4 ;
        int capasity=100;
        int element=3;
        int index=2;
        System.out.println("Original Array:");
        display(arr, size);


        if (insertion(arr, size, capasity, index, element) == 1) {
            size += 1; // Increase size after successful insertion
            System.out.println("Array after insertion:");
            display(arr, size);
        } else {
            System.out.println("Insertion failed: array is full.");
        }
    }
}