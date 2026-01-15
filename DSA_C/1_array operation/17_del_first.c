//In case of array delete the first element 
        //Time complexity is O(n)

#include <stdio.h>
int del_first(int arr[], int n)
{
    if (n == 0){
        printf("Array is empty: ");
        return n;
    }
    else{
        for (int i=0;i<n-1;i++){
            arr[i]=arr[i+1];
        }
        return n-1 ;
    }
}
int main(){
    int arr[10],n,i;
    printf("Enter the nuber of elements:");
    scanf("%d", &n);
    for (i=0;i<n;i++){
        scanf("%d", &arr[i]);
    }
    n=del_first(arr,n);    //Time complexity O(n)
    for(i=0;i<n;i++){
        printf("%d ",arr[i]);
    }
    return 0;
} 