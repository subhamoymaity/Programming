#include<stdio.h>
#include<stdlib.h>
    struct node{
        struct node*prev;
        int data;
        struct node*next;
    };
struct node*addEmptyList(struct node*head,int data){
    struct node*temp=malloc(sizeof(struct node));
    temp->prev=NULL;
    temp->data=data;
    temp->next=NULL;
    head=temp;
    return head;
}
struct node*addEnd(struct node*head,int data){
    struct node*tp;
    struct node*temp=malloc(sizeof(struct node));
    temp->prev=NULL;
    temp->data=data;
    temp->next=NULL;
    tp=head;
    while(tp->next!=NULL){
        tp=tp->next;
    }
    tp->next=temp;
    temp->prev=tp;
    return head;
}
struct node*createList(struct node*head){
    int data,n,i;
    printf("Enter the number nodes:");
    scanf("%d",&n);
    if(n==0){
        return head;
    }
    else{
    printf("Enter the element for the node 1:");
    scanf("%d",&data);
    head=addEmptyList(head,data);
    for(i=1;i<n;i++){
        printf("Enter the element for the node %d:",i+1);
        scanf("%d",&data);
        head=addEnd(head,data);
    }
    return head;
    }
}
int main(){
    struct node*head=NULL;
    struct node*ptr;
    head=createList(head);
    ptr=head;
    while(ptr!=NULL){
        printf("%d ",ptr->data);
        ptr=ptr->next;
    }
    return 0;
}