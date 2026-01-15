#include<stdio.h>
#include<stdlib.h>
struct node{
    int data ;
    struct node*link;
};
struct node* add_at_end(struct node *ptr,int data){
    struct node*temp=malloc(sizeof(struct node));
    temp->data=data;
    temp->link=NULL;
    ptr->link=temp;
    return temp;
}
struct node*del_last(struct node*head){
    if(head==NULL){
        printf("List of alrady empty:");
    }
    else if(head->link==NULL){
        free(head);
        head=NULL;
    }
    else{
        struct node*temp=head;
        struct node*temp2=head;
        while(temp->link!=NULL){
            temp2=temp;
            temp=temp->link;
        }
        temp2->link=NULL;
        free(temp);
        temp=NULL;
        /*   ----or----
    temp=head;
    while(temp->link->link !=NULL){
        temp=temp->link;
    }
    free(temp->link);
    temp->link=NULL;
    */
    }
    return head;
}
int main(){
    struct node *head=malloc(sizeof(struct node));
    head->data=10;
    head->link=NULL;
    struct node*ptr=head;
    int data;
    ptr=add_at_end(ptr,11);
    ptr=add_at_end(ptr,12);
    ptr=add_at_end(ptr,13);
    head=del_last(head);     //Time complexity is O(n)
    ptr=head;
    while (ptr != NULL) {
        printf("%d ", ptr->data);
        ptr = ptr->link;
    }

    return 0;
}
