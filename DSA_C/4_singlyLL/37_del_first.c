#include<stdio.h>
#include<stdlib.h>
struct node{
    int data;
    struct node*link;
};
struct node* add_at_end(struct node *ptr,int data){
    struct node *temp=malloc(sizeof(struct node));
    temp->data=data;
    temp->link=NULL;
    ptr->link=temp;
    return temp;
}
struct node* del_first(struct node *head){
    if (head==NULL){
        printf("Linked list is alrady empty:");
    }
    else{
        struct node*temp=head;
        head=head->link;
        free(temp);
        temp=NULL;
    }
    return head;
}
int main (){
    struct node*head=malloc(sizeof(struct node));
    head->data=10;
    head->link=NULL;
    struct node *ptr=head;
    ptr=add_at_end(ptr,11);
    ptr=add_at_end(ptr,12);

    head=del_first(head);   //Time complexity is O(1)
    ptr=head;
    while(ptr!=NULL){
        printf("%d ",ptr->data);
        ptr=ptr->link;
    }
    return 0;
}


