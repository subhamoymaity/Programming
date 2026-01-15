#include<stdio.h>
int bs(int arr[],int lb,int ub,int item){
    int mid=(lb+ub)/2;
    if(lb>ub){
        return 0;
    }
    else{
        if(arr[mid]==item){
            return 1;
        }
        else if(arr[mid]>item){
            return bs(arr,lb,mid-1,item);
        }
        else{
            return bs(arr,mid+1,ub,item);
        }
    }
}
int main(){
    int arr[5]={1,2,3,4,5};
    int size=sizeof(arr)/sizeof(int);
    int flag=0;
    flag=bs(arr,0,size-1,3);
    if (flag==1){
        printf("Item found.");
    }
    else{
        printf("Item not found.");
    }
    return 0;
}