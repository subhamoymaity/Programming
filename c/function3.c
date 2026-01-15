#include<stdio.h>

/*int sum(int a,int b);
void printtable(int n);

int main(){
    int a,b,s,n;
    printf("enter first number:");;
    scanf("%d",&a);
    printf("enter second number:");
    scanf("%d",&b);
    s=sum(a,b);
    printf("sum of two numbers is:%d\n",s);

    printf("enter number:");
    scanf("%d",&n);

    printtable(n);   //argument(n)/actual parameter

return 0;
}

int sum(int x,int y){
    return x+y;
}
void printtable(int n){  //parameter(n)/formal parameter
  for(int i=1;i<=10;i++){
    printf("%d\n",i*n);
  }
}
*/
void sum(int a,int b);
void printtable(int n);

int main(){
    int a,b,s,n;
    printf("enter firdt number:");;
    scanf("%d",&a);
    printf("enter firdt number:");
    scanf("%d",&b);
    sum(a,b);
   // printf("sum of two numbers is:%d\n",s);

    printf("enter number:");
    scanf("%d",&n);

    printtable(n);   //argument(n)/actual parameter

return 0;
}

void sum(int a,int b){
    int s=a+b;
    printf("sum of tow number is %d\n",s);
}
void printtable(int n){  //parameter(n)/formal parameter
  for(int i=1;i<=10;i++){
    printf("%d\n",i*n);
  }
}