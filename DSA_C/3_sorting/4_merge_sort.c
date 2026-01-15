#include <stdio.h>
int a[100],b[100];
void printarry(int a[],int n){
    for(int i=0;i<n;i++){
        printf("%d  ",a[i]);
    }
}
void merge(int low,int mid,int high ){
    int i,j,k;
    i=low;
    j=mid+1;
    k=low;
    while(i<=mid && j<=high){
        if(a[i]<a[j]){
            b[k]=a[i];
            i++;  k++;          
        }
        else{
            b[k]=a[j];
            j++;  k++;
        }  
    }
    while(i<=mid){
        b[k]=a[i];
        i++; k++;     
    }
    while(j<=high){
        b[k]=a[j];
        j++;  k++;
    }
    for(k=0;k<=high;k++){
        a[k]=b[k];
    }
}
void mergesort(int low,int high){
    int mid;
    mid=(low+high)/2;
    if(low<high){
        mergesort(low,mid);
        mergesort(mid+1,high);
        merge(low,mid,high);
    }
}
int main(){
    int n;
    printf("Enter the size of the array: ");
    scanf("%d", &n);
    printf("Enter the arry elements.");
    for(int i=0;i<n;i++){
        scanf("%d",&a[i]);
    }
    printf("\n");
    printf("The original arry Elements..\n");
    printarry(a,n);
    printf("\n");
    mergesort(0,n-1);
    printf("Arry in sorted order \n");
    printarry(a,n);
    return 0;
}


