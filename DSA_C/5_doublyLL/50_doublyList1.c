#include<stdio.h>
#include<stdlib.h>
struct node{
    struct node*prev;
    int data;
    struct node*next;
};
struct node*addToEmptylist(struct node*head,int data){
    struct node*temp=malloc(sizeof(struct node));
    temp->prev=NULL;
    temp->data=data;
    temp->next=NULL;
    head=temp;
    return head;
}
struct node* add_beg(struct node*head,int data){
    struct node*temp=malloc(sizeof(struct node));
    temp->prev=NULL;
    temp->data=data;
    temp->next=NULL;
    temp->next=head;
    if(head!=NULL){
    head->prev=temp;
    }
    head=temp;
    return head;
}
struct node*add_end(struct node*head,int data){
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
struct node*addAfterPos(struct node*head,int data,int pos){
    struct node*newp=NULL;
    struct node*temp=head;
    struct node*temp2=NULL;
    newp=addToEmptylist(newp,data);
    while(pos!=1){
        temp=temp->next;
        pos--;
    }
    if(temp->next==NULL){
        temp->next=newp;
        newp->prev=temp;
    }
    else{
        temp2=temp->next;//Initially will point
        temp->next=newp;
        temp2->prev=newp;
        newp->next=temp2;
        newp->prev=temp;     
    }
    return head;
}
struct node*addBeforPos(struct node*head,int data,int pos){
    struct node*newp=NULL;
    struct node*temp=head;
    struct node* temp2=NULL;
    newp=addToEmptylist(newp,data);
    while(pos>2){
        temp=temp->next;
        pos--;
    }
    if(pos==1){
        head=add_beg(head,data);
    }
    else{
        temp2=temp->next;
        temp->next=newp;
        temp2->prev=newp;
        newp->prev=temp;
        newp->next=temp2;
    }
    return head;

}

int main(){
   /* struct node*head=malloc(sizeof(struct node));
    head->prev=NULL;
    head->data=10
    head->next=NULL;    */
    struct node*head=NULL;
    struct node*ptr;
    head=addToEmptylist(head,11);
    head=add_beg(head,10);
    head=add_end(head,12);
    head=addAfterPos(head,15,1);
    head=addBeforPos(head,9,1);
    ptr=head;
    while(ptr!=NULL){
        printf("%d ",ptr->data);
        ptr=ptr->next;
    }
    return 0;

}