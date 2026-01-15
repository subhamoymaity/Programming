#include <stdio.h>
void printarry(int a[],int n){
    for(int i=0;i<n;i++){
        printf("%d  ",a[i]);
    }
}

void insertion(int a[],int n){
    int key;
    for(int i=1;i<=n-1;i++){
        key=a[i];
        for(int j=i;j>=0;j--){
            if(key<a[j]){
                a[j+1]=a[j];
                a[j]=key;
            }
        }
    }
}

int main (){
    int n;
    printf("Enter the number of element: ");
    scanf("%d",&n);
    int a[n];
    printf ("Enter the array Elements: ");
    for(int i=0;i<n;i++){
        scanf("%d",&a[i]);
    }
    printf("the array original elements are: \n");
    printarry(a,n);
    printf("\n");
    insertion(a,n);
    printf("Array in sorted order is:\n");
    printarry(a,n);

    return 0;
}
