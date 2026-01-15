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
struct node*delFirst(struct node*head){
    if (head == NULL) {
        return NULL;
    }
    struct node*temp=head;
    head=head->next;
    free(temp);
    temp=NULL;
    head->prev=NULL;
//         or
/*  head=head->next;
    free(head->next);
    head->next=NULL;     */
    
    return head;
}
void*printList(struct node*head){
    struct node*ptr=head;
    while(ptr!=NULL){
        printf("%d  ",ptr->data);
        ptr=ptr->next;
    }
    printf("\n");
}
int main (){
    struct node*head=NULL;
    head=addEmptyList(head,10);
    head=add_end(head,11);
    head=add_end(head,12);
    printf("Before deletion..\n");
    printList(head);
    head=delFirst(head);
    printf("After deletion..\n");
    printList(head);
    return 0;
}