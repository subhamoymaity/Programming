#include<stdio.h>
#include<stdlib.h>
struct node{
    int data;
    struct node*link;
};
struct node*add_at_end(struct node*ptr,int data){
    struct node*temp=malloc(sizeof(struct node));
    temp->data=data;
    temp->link=NULL;
    ptr->link=temp;
    return temp;
}
struct node*reverse(struct node*head){
    struct node*temp=NULL;
    struct node*temp2=NULL;
    while(head!=NULL){
        temp2=head->link;
        head->link=temp;
        temp=head;
        head=temp2;
    }
    head=temp;
    return head;
}
int main(){
    struct node*head=malloc(sizeof(struct node));
    head->data=10;
    head->link=NULL;
    struct node*ptr=head;
    int data;
    ptr=add_at_end(ptr,11);
    ptr=add_at_end(ptr,12);
    ptr=add_at_end(ptr,13);
    head=reverse(head);
    ptr=head;
    while(ptr!=NULL){
        printf("%d ",ptr->data);
        ptr=ptr->link;
    }
    return 0;

}