package C_ArrayOperation;

import java.util.*;

public class C_add_end1 {
    public static void main(String[] args) {
        Scanner r = new Scanner(System.in);

        System.out.print("Enter the size of the array: ");
        int size = r.nextInt();

        int[] array = new int[size + 1];

        System.out.println("Enter the elements of the array:");
        for (int i = 0; i < size; i++) {
            array[i] = r.nextInt();
        }

        System.out.print("Enter the element to add at the end: ");
        int element = r.nextInt();

        array[size] = element;  // Adding element at the end

        System.out.println("Array after adding element at the end:");
        for (int i = 0; i < size + 1; i++) {
            System.out.print(array[i] + " ");
        }

        r.close();
    }
}
