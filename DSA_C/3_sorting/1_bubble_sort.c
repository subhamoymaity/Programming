#include <stdio.h>
void printArray(int A[], int n)
{
    for (int i = 0; i < n; i++)
    {
        // printf("Enter the arrays : ");
        printf("%d  ", A[i]);
    }
    printf("\n");
}
void bubblesort(int *A, int n)
{
    int temp;
    int flag = 0;
    for (int i = 0; i < n - 1; i++) // For number of pass
    {
        printf("working on the pass number : %d \n", i + 1);
        flag = 1;
        for (int j = 0; j < n - 1-i; j++) // For number of comparisn in each pass
        {
            if (A[j] > A[j + 1])
            {
                temp = A[j];
                A[j] = A[j + 1];
                A[j + 1] = temp;
                flag = 0;
            }
        }
        if (flag == 1)
        {
            printf("best case, Array is alredy sorted.\n");
            break; // or return;
        }
    }
}

int main()
{
    int A[10] = {5, 2, 4, 3, 1};
    int n = 5;
    printArray(A, n); // printing the Array before sorting
    bubblesort(A, n); // Function to short the Array
    printf("Print the sorted Array: \n");
    printArray(A, n); // printing the Array after sorting
    return 0;
}