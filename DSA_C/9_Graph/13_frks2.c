        //frks = fraction of knapshake problem - gredy method- both
#include <stdio.h>

void bubble_sort_decr(float ratios[], int n) {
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

void frks(int w[], int p[], int n, int m) {
    float x[n];
    int cu = m;
    int i;
    int total_profit = 0;

    for (i = 0; i < n; i++) {
        if (cu > 0 && w[i] <= cu) {
            cu -= w[i];
            total_profit += p[i];
            x[i] = 1.0;
        } else {
            break;
        }
    }

    if (cu > 0) {
        total_profit += (cu * p[i] / w[i]);
        x[i] = (float)cu / w[i];
    }

    for (i = 0; i < n; i++) {
        printf("Item %d: %.3f\n", i + 1, x[i]);
    }
    printf("Total Profit: %d\n", total_profit);
}

int main() {
    int w[] = {2,3,5,15,1,4,1};
    int p[] = {10,5,15,7,6,18,3};
    int n, m;

    printf("Enter the number of items: ");
    scanf("%d", &n);

    printf("\nEnter the capacity of the bag: ");
    scanf("%d", &m);

    float ratios[n];
    int i;

    for (i = 0; i < n; i++) {
        ratios[i] = (float)p[i] / w[i];
    }

    bubble_sort_decr(ratios, n);

    printf("\nSorted profit-to-weight ratios (max to min):\n");
    for (i = 0; i < n; i++) {
        printf("%.2f\n", ratios[i]);
    }
    printf("\n");
    frks(w, p, n, m);

    return 0;
}
