#include<stdio.h>
int ls(int arr[],int lb,int ub,int item){
    if(lb>ub){
        return 0;
    }
    else{
        if((item==arr[lb])){
        return 1;
        }
        else{
            return ls(arr,lb+1,ub,item);
        }
    }  
}
int main(){
    int arr[5]={1,2,3,4,5};
    int size=sizeof(arr)/sizeof(int);
    printf("size of the array is %d .",size);
    int flag=0;
    flag=ls(arr,0,size-1,3);
    if (flag==1){
        printf("\n Item found.");
    }
    else{
        printf("Item not found.");
    }
    return 0;
}
  