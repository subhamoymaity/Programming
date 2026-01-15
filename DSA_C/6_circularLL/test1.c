#include<stdio.h>
#include<stdlib.h>
struct node{
    int data;
    struct node*next;
};
struct node*addEmpty(int data){
    struct node*temp=malloc(sizeof(struct node));
    if(temp==NULL){
        printf("Memory allocation is failed.");
        exit(1);
    }
    temp->data=data;
    temp->next=temp;
    return temp;
}
struct node*addbeg(struct node*tail,int data){
    struct node*temp=malloc(sizeof(struct node));
    if(temp==NULL){
        printf("Memory allocation is failed.");
        exit(1);
    }
    temp->data=data;
    temp->next=tail->next;
    tail->next=temp;
    return tail;
}
struct node*addend(struct node*tail,int data){
    struct node*temp=malloc(sizeof(struct node));
    temp->data=data;
    temp->next=NULL;
    temp->next=tail->next;
    tail->next=temp;
    tail=tail->next;
    return tail;
}
struct node*addanypos(struct node*tail,int data,int pos){
    struct node*temp=malloc(sizeof(struct node));
    temp->data=data;
    temp->next=NULL;
    struct node*p=tail->next;
    while(pos>1){
        p=p->next;
        pos--;
    }
    if(p==tail){
        temp->next=tail->next;
        tail->next=temp;
        tail=tail->next;
    }
    else{
        temp->next=p->next;
        p->next=temp;
    }
    return tail;
}
void print(struct node*tail){
    if(tail==NULL){
        printf("List is Empty.");
        return ;
    }
    struct node*p=tail->next;
    do{
        printf("%d  ",p->data);
        p=p->next;
    }
    while(p!=tail->next);
}
int main(){
    int data=11;
    struct node*tail;
    tail=addEmpty(data);
   tail=addbeg(tail,12);
   tail=addend(tail,13);
   print(tail);
    return 0;
}
  
