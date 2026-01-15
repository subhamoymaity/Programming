//counting and printing the element in array
#include <stdio.h>
void count(int arr[],int n){
   printf("print the no of element of the array %d \n ",n);
   
 }
void print(int arr[],int n){
    printf("array elements: ");
    for(int i=0; i<n;i++){
         printf("%d ",arr[i]);  
    }
   printf("\n");
}
int main(){
    int arr[]={12,14,13,};
    int n=sizeof(arr)/sizeof(int);
   // int n=sizeof(arr)/sizeof(arr[0]);
    count(arr,n);
    print(arr,n);
    return 0;
} 
