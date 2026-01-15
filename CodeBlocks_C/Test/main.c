#include<stdio.h>
 void display(int a[],int n){
    for(int i=0;i<n;i++){
        printf("%d ",a[i]);
    }
    printf("\n");
 }
 void indDeletion(int a[],int index,int size,int element){
    for(int i=index;i<size-1;i++){
        a[i]=a[i+1];
    }
 }
 int main(){
    int a[10]={12,32,23,45,76};
    int size=5,element=23,index=2;
    display(a,size);
    indDeletion(a,index,size,element);
    size--;
    display(a,size);
    return 0;
 }
