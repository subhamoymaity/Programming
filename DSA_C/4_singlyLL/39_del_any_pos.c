#include<stdio.h>
#include<stdlib.h>
struct node{
    int data ;
    struct node*link;
};
struct node*add_at_end(struct node*ptr,int data){
    struct node *temp=malloc(sizeof(struct node));
    temp->data=data;
    temp->link=NULL;
    ptr->link=temp;
    return temp;
}
struct node*del_at_pos(struct node **head,int pos){
//current -> pointer point the node which we want to delete 
//previous -> pointer point the node just before the node which we want delete
    struct node*current=*head;
    struct node*previous=*head;
    if(*head==NULL){
        printf("linked list is empty. ");
    }
    else if(pos==1){
        *head=current->link;
        free(current);
        current=NULL;
    }
    else if(head){   //is (non-null)
        while(pos!=1){
            previous=current;
            current=current->link;
            pos--;
        }
    previous->link=current->link;
    free(current);
    current=NULL;
    }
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
    int pos;
    del_at_pos(&head,3);
    ptr=head;
    while(ptr!=NULL){
        printf("%d ",ptr->data);
        ptr=ptr->link;
    }
    return 0;

}