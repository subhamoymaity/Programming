#include <stdio.h>
void printarray(int a[],int n){
     for (int i = 0; i < n; i++)
    {
        printf("%d ", a[i]);
    }
    printf("\n");
}
void selection_sort(int arr[], int n)
{
    int temp;
    for (int i = 0; i < n-1; i++)
    {
        int min_index = i; // Assume the current element is the minimum
        for (int j = i + 1; j < n; j++) // Finding the minimum element
        {
            if (arr[j] < arr[min_index])
            {
                min_index = j; // Update the index of the minimum element
            }
        }
        // Swap the minimum element with the current element (at index i)
        temp = arr[i];
        arr[i] = arr[min_index];   
        arr[min_index] = temp;
    }
}

int main()
{
    int n;
    printf("Enter the size of the array..");
    scanf("%d", &n);
    int arr[10];
    printf("Enter %d elements for the array: \n", n);
    for (int i = 0; i < n; i++)
    {
        scanf("%d", &arr[i]);
    }
    printf("the array original elements are: \n");
    printarray(arr,n);
    selection_sort(arr, n);
    printf("The sorted array are..");
    printarray(arr,n);
    return 0;
}