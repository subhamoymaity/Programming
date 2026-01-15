#include<stdio.h>
void main(){
    int a[5]={1,3,2,6,3},i=0,f=0,item;
    printf("input the searching item: ");
    scanf("%d",& item);
    while(i<5){
        if(a[i]==item){
            f=1;
            break;
        }
        i++;
    }
    if(f==1){
        printf("item %d found in index %d",item,i);
    }
    else{
        printf("Item not found");
    }
}


/*#include<stdio.h>
void main(){
    int a[5],i=0,j,item,f=0;
    printf("Enter the array element: ");
    for(j=0;j<5;j++){
        scanf("%d",&a[j]);
    }
    printf("input the searching item: ");
    scanf("%d",& item);
    while(i<5){
        if(a[i]==item){
            f=1;
            break;
        }
        i++;
    }
    if(f==1){
        printf("item %d found in index %d\n",item,i);
    }
    else{
        printf("Item not found");
    }

}
*/
