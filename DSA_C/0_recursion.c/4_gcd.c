#include<stdio.h>
int gcd(int n2,int n1){
    if(n2%n1==0){
        return n1;
    }
    else{
        return gcd(n1,n2%n1);
    }
}
int main(){
    int n1=15;
    int n2=18;
    int g=gcd(n2,n1);
    printf("gcd is.. %d.",g);
    return 0;
}