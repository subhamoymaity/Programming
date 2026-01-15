#include <stdio.h>

int linearSearch(int arr[], int size, int item) {
    // Base case
    if (size == 0) {
        return 0;
    }
    if (arr[0] == item) {
        return 1;
    }
    // Recursive case: 
    return linearSearch(arr + 1, size - 1, item);
}

int main() {
    int a[5] = {1, 2, 3, 4, 5};
    int item, found;
    printf("Input searching item: ");
    scanf("%d", &item);
    found = linearSearch(a, 5, item);

    if (found) {
        printf("Item found.\n");
    } else {
        printf("Item not found.\n");
    }
    return 0;
}
