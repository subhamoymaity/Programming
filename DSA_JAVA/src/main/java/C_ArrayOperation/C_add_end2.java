package C_ArrayOperation;

import java.util.Scanner;

public class C_add_end2 {
    
    static int addAtEnd(int[] a, int[] b, int freePos, int data, int n) {
        for (int i = 0; i < n; i++) {
            b[i] = a[i];
        }
        b[freePos] = data;
        freePos++;
        return freePos;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the number of elements in the array: ");
        int n = scanner.nextInt();

        int[] a = new int[n];
        System.out.println("Enter elements one by one: ");
        for (int i = 0; i < n; i++) {
            a[i] = scanner.nextInt();
        }

        int size = a.length;
        int freePos = n;

        if (n == size) {
            int[] b = new int[size + 1];
            System.out.print("Enter the element to add at the end: ");
            int data = scanner.nextInt();
            freePos = addAtEnd(a, b, freePos, data, size);
            System.out.println("Array after adding element at the end:");
            for (int i = 0; i < freePos; i++) {
                System.out.print(b[i] + " ");
            }
        }

        scanner.close();
    }
}
