#include <stdio.h>

void bubble_sort(float ratios[], int n) {
    int i, j;
    float temp;
    
    for (i = 0; i < n - 1; i++) {
        for (j = 0; j < n - 1 - i; j++) {
            if (ratios[j] < ratios[j + 1]) {
                temp = ratios[j];
                ratios[j] = ratios[j + 1];
                ratios[j + 1] = temp;
            }
        }
    }
}

void frks(int w[], int n, int m) {
    float x[n];
    int cu = m;
    int i;

    for (i = 0; i < n; i++) {
        if (w[i] > cu)
            break;
        
        x[i] = 1.0;
        
        cu -= w[i];
    }
    if (i < n) {
        float fr = cu / (float)w[i];
        x[i] = fr;
    }

    for (i = 0; i < n; i++) {
        printf("Item %d: %.2f\n", i + 1, x[i]);
    }
}
int main() {
    int w[] = {30, 20, 40}; 
    int p[] = {60, 100, 120}; 
    int n, m;

    printf("Enter the number of items: ");
    scanf("%d", &n);

    printf("\nEnter the capacity of the bag: ");
    scanf("%d", &m);

    float ratios[n]; // Array to store profit-to-weight ratios
    int i;

    // Calculate profit-to-weight ratios for each item
    for (i = 0; i < n; i++) {
        ratios[i] = (float)p[i] / w[i];
        printf("%.2f\n", ratios[i]);
    }

    // Apply bubble sort to sort the ratios
    bubble_sort(ratios, n);

    // Output the sorted ratios
    printf("\nSorted profit-to-weight ratios:\n");
    for (i = 0; i < n; i++) {
        printf("%.2f\n", ratios[i]);
    }

    // Pass sorted ratios to frks function
    frks(w, n, m);

    return 0;
}
