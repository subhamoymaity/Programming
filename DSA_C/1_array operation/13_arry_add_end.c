/*//Add at end in an arry (when arry is not full)   0(1)
#include <stdio.h>
int add_at_end(int arr[], int freepos, int data, int n ) {
    if (freepos < 10) {
        arr[freepos] = data;
        freepos++;
    } else {
        printf("Array is full\n");
    }
    return freepos;
}
int main(){
    int arr[10],n,freepos;
    printf("the no. of elements is: ");
    scanf("%d",&n);

    printf("the arry elements are :");
    for(int i=0;i<n;i++){
     scanf("%d",&arr[i]);
    }
    freepos=n;
    freepos=add_at_end(arr,freepos,23,n);

    for(int i=0;i<freepos;i++){
        printf("%d  ",arr[i]);
    }
    return 0;
}
*/
 
    //Add at end in an arry (when arry is full)   0(1)

#include<stdio.h>
 int add_at_end(int a[],int b[],int freepos,int data,int n){
     for(int i=0;i<n;i++){
         b[i]=a[i];
     }
     b[freepos]=data;
    freepos++;
     return freepos;
    }
int main (){
    int n,freepos;
    printf("the no. of element in the array: ");
    scanf("%d",&n);
    int a[n];
     printf("one by one element in the array: ");
     for(int i=0;i<n;i++){
        scanf("%d",&a[i]);
    }
    int size=sizeof(a)/sizeof(int);
    //printf("%d",size);
    freepos=n;
    if(n==size){
        int b[size+2];
        freepos=add_at_end(a,b,freepos,24,size);
        for(int i=0;i<freepos;i++){
            printf("%d ",b[i]);
        }
    }
    return 0;
}

