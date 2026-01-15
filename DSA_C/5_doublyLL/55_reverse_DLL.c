#include <stdio.h>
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
struct node*add_end(struct node*head,int data){
    struct node*temp=malloc(sizeof(struct node));
    struct node*tp=head;
    while(tp->next!=NULL){
        tp=tp->next;
    }
    temp->prev=NULL;
    temp->data=data;
    temp->next=NULL;
    tp->next=temp;
    temp->prev=tp;
    return head;
}
struct node*reverse(struct node*head){
    struct node*ptr1=head;
    struct node*ptr2=ptr1->next;
    ptr1->next=NULL;
    ptr1->prev=ptr2;
    while(ptr2!=NULL){
        ptr2->prev=ptr2->next;
        ptr2->next=ptr1;
        ptr1=ptr2;
        ptr2=ptr1->prev;
    }
    head=ptr1;
    return head;
}
void printList(struct node*head){
    struct node*ptr=head;
    while(ptr!=NULL){
        printf("%d  ",ptr->data);
        ptr=ptr->next;
    }
    printf("\n");
}
int main(){
    struct node*head=NULL;
    head=addEmptyList(head,10);
    head=add_end(head,11);
    head=add_end(head,12);
    printf("Before reverse..\n");
     printList(head);
    head=reverse(head);
    printf("After reverse...\n");
    printList(head);
    return 0;
}
