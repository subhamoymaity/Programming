#include<stdio.h>
 
 void display(int array[],int n){
    for(int i=0;i<n;i++){
        printf("%d   ",array[i]);
    }
    printf("\n");
 }
 int indInsertion(int array[],int size,int element,int capasity,int index)
 {
    if(size>=capasity){
        return -1;
    }
    for(int i=size-1;i>=index;i--){
        array[i+1]=array[i];
    }
    array[index]=element;
    return 1;
 }
int main(){
    int array[100]={7,8,12,27,88};
     int size=5 ,element=45,index=3,capasity=100;
    display(array,size);
    indInsertion(array,size,element,100,index);
    size+=1;
    display(array,size);
     return 0;
}
