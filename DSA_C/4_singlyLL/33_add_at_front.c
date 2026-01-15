#include<stdio.h>
#include <stdlib.h>
struct node{
    int data;
    struct node *link;
};
void add_beg(struct node **head,int data){                                                                                                                                                                                                                                                                                                                                                          
    struct node *ptr=malloc(sizeof(struct node));
    ptr->data=data;
    ptr->link=NULL;
    ptr->link=*head;
   *head=ptr;
}

int main(){
    struct node *head=malloc(sizeof(struct node));
    head->data=45;
    head->link=NULL;
struct node*ptr=malloc(sizeof(struct node));
    ptr->data=46;
    ptr->link=NULL;
    head->link=ptr;
 
    int  data=44;
    add_beg(&head,data);    //Time complexity: O(1)
    ptr=head;
while(ptr!=NULL){
    printf("%d ",ptr->data);
    ptr=ptr->link;
    }
    return 0;
}
/*
#include<stdio.h>
#include <stdlib.h>
struct node{
    int data;
    struct node *link;
};
struct node *add_beg(struct node *head,int data){
    struct node *ptr=malloc(sizeof(struct node));
    ptr->data=data;
    ptr->link=NULL;

    ptr->link=head;
    head=ptr;
    return head;
}

int main(){
struct node *head=malloc(sizeof(struct node));
head->data=45;
head->link=NULL;
struct node*current=malloc(sizeof(struct node));
current->data=46;
current->link=NULL;
head->link=current;
 
int  data=44;
head=add_beg(head,data);
current=head;
while(current!=NULL){
    printf("%d ",current->data);
    current=current->link;
    }
    return 0;
}
*/

