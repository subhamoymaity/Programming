#include<stdio.h>
 void display(int arr[],int n){
    for(int i=0;i<n;i++){
        printf("%d ",arr[i]);
    }
    printf("\n");
 }
 void indDeletion(int arr[],int index,int size,int element){
    for(int i=index;i<size-1;i++){
        arr[i]=arr[i+1];
    }
 }
 int main(){
    int arr[10]={12,32,23,45,76};
    int size=5,element=23,index=2;
    display(arr,size);
    indDeletion(arr,index,size,element);
    size--;
    display(arr,size);
    return 0;
 }
