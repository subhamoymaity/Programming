// #include<stdio.h>
// int add_beg(int arr[],int n,int data){
//     for(int i=n-1;i>=0;i--){
//         arr[i+1]=arr[i];
//     }
//     arr[0]=data;
//     return n+1;
// }
// int main(){
//     int arr[10],n;
//     printf("no of elements in the array are : ");
//     scanf("%d",&n);
//     printf("each elements are: ");
//     for(int i=0;i<n;i++){
//         scanf("%d",&arr[i]);
//     }
//     n=add_beg(arr,n,3);
//     n=add_beg(arr,n,2);
//     n=add_beg(arr,n,1);
//     printf("the updated array are:");
//     for(int i=0;i<n;i++){
//         printf("%d  ",arr[i]);
//     }
//     return 0;
// }

#include<stdio.h>
int add_beg(int arr[],int n,int data){
    for(int i=n-1;i>=0;i--){
        arr[i+1]=arr[i];
    }
    arr[0]=data;
    return n+1;
}
int main(){
    int arr[10],n,i;
    printf("The no. of elements: ");
    scanf("%d",&n);
    printf("Each elements are: ");
    for(i=0;i<n;i++){
         scanf("%d",&arr[i]);
    }
    n=add_beg(arr,n,3);
    printf("The updated array: ");
    for(i=0;i<n;i++){
        printf("%d ",arr[i]);
    
    }
    return 0;
}
   