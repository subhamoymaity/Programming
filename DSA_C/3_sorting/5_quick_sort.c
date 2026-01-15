#include <stdio.h>
int A[100];
void printarry(int a[],int n){
    for(int i=0;i<n;i++){
        printf("%d  ",a[i]);
    }
}
int partition(int low, int high)
{
    int pivot = A[low]; 
    int i = low + 1;
    int j = high;
    int temp;
    
    while (i <= j) {
        while (A[i] <= pivot && i <= high)
            i++;
        while (A[j] > pivot)
            j--;
        if (i < j) {
            temp = A[i];
            A[i] = A[j];
            A[j] = temp;
        }
    }
    // Swap A[low] and A[j]
    temp = A[low];
    A[low] = A[j];
    A[j] = temp;
    return j;
}
void quicksort(int low, int high)
{
    int j;  //j = partitionindex; (Index of pivot after partition)
    if (low < high)
    {
        j = partition(low, high);
        quicksort(low, j-1);
        quicksort(j + 1, high);
    }
}
int main()
{
    int n;
    printf("Entr the size of the array:");
    scanf("%d", &n);
    printf("Enter %d elements for the array: \n", n);
    for (int i = 0; i < n; i++)
    {
        scanf("%d", &A[i]);
    }
    printf("the original array elements are: \n");
    printarry(A,n);
    printf("\n");
    quicksort(0, n - 1);
    printf("Array in sorted order is:\n");
    printarry(A,n);
    return 0;
}
