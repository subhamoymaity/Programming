#include<stdio.h>
#include<stdlib.h>
int stack[5],top=-1;
void push();
void pop();
void show();
void main(){
    printf("1. push\n");
    printf("2. pop\n");
    printf("3. show\n");
    printf("4. Exit\n");
    int ch;
    while(1){
        printf("Enter choice: ");
        scanf("%d",&ch);
        switch(ch){
            case 1:push();
            break;
            case 2:pop();
            break;
            case 3:show();
            break;
            case 4:exit(0);
            break;
            default:printf("Invalide option.\n");
        }
    }
}
void push(){
    int item,a;
    if(top==5-1){
        printf("Stack is full.\n");
    }
    else{
        printf("push the element for stack:  ");
        scanf("%d",&item);
            top=top+1;
            stack[top]=item;
    }
}

void pop(){
    int item;
    if(top==-1){
        printf("Stack is Empty.\n");
    }
    else{
        printf("pop the element from stack:%d  \n",stack[top]);
        top=top-1;
    }
}
void show(){
    int i;
    if(top==-1){
        printf("Stack is Empty.");
    }
    else{
        printf("Stack elements are..\n");
        for(i=top;i>=0;i--){
            printf("%d  ",stack[i]);
        }
    }
    printf("\n");
}
