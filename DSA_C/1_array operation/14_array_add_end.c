#include <stdio.h>

// Function to add an element at the end of an array if it's not full
int add_at_end(int arr[], int freepos, int data, int size) {
    if (freepos < size) {
        arr[freepos] = data;
        freepos++;
    } else {
        printf("Array is full\n");
    }
    return freepos;
}

int main(){
    int a[4], n, freepos;

   // Input the number of elements in the array
    printf("Enter the number of elements in the array: ");
    scanf("%d", &n);

    // Input the elements one by one
    printf("Enter elements one by one: ");
    for (int i = 0; i < n; i++) {
        scanf("%d", &a[i]);
    }

    int size = sizeof(a) / sizeof(int);
    freepos = n;
printf("Array size: %d\n",size);
    // Check if the array is full, and if not, add 24 at the end
    if (n == size) {
        int b[size + 1];
        for (int i = 0; i < n; i++) {
            b[i] = a[i];
        }
        b[freepos] = 24;
        freepos++;
        for (int i = 0; i < freepos; i++) {
            printf("%d ", b[i]);
        }
    } else if (n < size) {
        freepos = add_at_end(a, freepos, 24, size);
        for (int i = 0; i < freepos; i++) {
            printf("%d ", a[i]);
        }
    }

    return 0;
}
