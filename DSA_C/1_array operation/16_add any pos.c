//In case of array add element in any position .
//            time complexity is O(n)

#include<stdio.h>
void add_at_pos(int arr[],int arr2[],int size,int pos,int data){
    int index=pos-1;
    int i,j;
    for(i=0;i<index;i++){
        arr2[i]=arr[i];
    }
    arr2[index]=data;
    for(j=index,i=index+1;j<size,i<size+1;j++,i++){
        arr2[i]=arr[j];
    }
}
int main(){
    int arr[]={1,2,3,4,6,7,8,9,10,11};
    int pos=5,data=5;
    int size=sizeof(arr)/sizeof(arr[0]);
    int arr2[size+1];
    add_at_pos(arr,arr2,size,pos,data);
    for(int i=0;i<size+1;i++){
        printf("%d ",arr2[i]);
    }
    return 0;
}

/*
                    REMEMBER
We can't return an array from a function because an array 
created in the function is local to that function.

This is the reason why arr2[] has been passed as a parameter 
to a function.

//Passing arr2 (name of the array) is equivalent to passing the 
address of the first block of arr2. So the changes made in called
 function will be reflected in the caller function.
*/
