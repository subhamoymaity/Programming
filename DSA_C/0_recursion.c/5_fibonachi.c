/*
#include <Stdio.h>
int main(){
    int a=0,b=1,c,n;
    printf ("Enter the number of term.. ");
    scanf("%d",&n);
    for(int i=1;i<=n;i++){
        printf("%d  ",a);
        c=a+b;
        a=b;
        b=c;
    }
}
*/

#include <Stdio.h>
int fibonachi(int n){
    if(n==0){
        return 0;
    }
    else if (n==1){
        return 1;
    }
    else{
        return fibonachi(n-1)+fibonachi(n-2);
    }
}

int main(){
    int n;
    printf ("Enter the number of term.. ");
    scanf("%d",&n);
    for(int i=0;i<n;i++){
        printf("%d  ",fibonachi(i));
    }
    return 0;
}

