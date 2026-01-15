#include<stdio.h>
int main(){
    int a[5]={3,5,7,8,9},lr=0,up=4,mid,f=0,item;
    int size=sizeof(a)/sizeof(int);
    printf("input the searching item: ");
    scanf("%d",& item);
    while(lr<=up){
        mid=(lr+up)/2;
        if(a[mid]==item){
            f=1;
            break;
        }
       else if(a[mid]<item){
        lr=mid+1;
       }
       else{
        up=mid-1;
       }
    }
    if(f==1){
        printf("item %d found in index %d\n",item,mid);
    }
    else{
        printf("Item not found");
    }
    return 0;
}
