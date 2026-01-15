#include<stdio.h>
/*
int sum(int a,int b);

int main(){
    int m,n,s;
    printf("Enter  first number: ");
    scanf("%d",&m);
    printf("Enter a second number: ");
    scanf("%d",&n);
    s=sum(m,n);
    printf("sum of two numbers is:%d\n",s);
    return 0;
}

int sum(int a,int b){
    return a+b;
}
*/

void a(float value);

int main(){
    float value=190.0;
    a(value);
    printf("The value is: %f",value);
    return 0;
}
void a(float value){
value=value+(value*0.14);
printf("the value is:%f\n",value);

}