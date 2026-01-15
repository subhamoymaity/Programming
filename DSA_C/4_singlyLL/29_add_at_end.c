#include<stdio.h>
#include<stdlib.h>
struct node {
    int data;
    struct node*link;
};

void print(struct node*head){
    struct node*ptr=head;
    while(ptr!=NULL){
        printf("%d  ",ptr->data);
        ptr=ptr->link;
    }
}
struct node* add_at_end(struct node *head,int data){
    struct node *ptr,*temp;
    ptr=head;
    temp=(struct node*)malloc(sizeof(struct node));
    temp->data=data;
    temp->link=NULL;
    while(ptr->link!=NULL){
        ptr=ptr->link;
    }
    ptr->link=temp;
    return head;
    }

int main(){
struct node *head =(struct node*)malloc(sizeof(struct node));
head->data=41; 
head->link=NULL;

struct node *current =(struct node*)malloc(sizeof(struct node));
current->data=42; 
current->link=NULL;
head->link=current;

struct node *current1 =(struct node*)malloc(sizeof(struct node));
current1->data=43; 
current1->link=NULL;
current->link=current1;

struct node* ptr=head;
ptr=add_at_end(ptr,44);//can pass ptr also
ptr=add_at_end(head,46);
print(head);
// printf("Avilable data in each code are: ");
//     while (ptr!=NULL){
//         printf("%d  ",ptr->data);
//         ptr=ptr->link;
//     }
//      printf("\n");
return 0;
}





/*#include <stdio.h>
#include<stdlib.h>
struct node{
    int data;
    struct node *link;
};
struct node* add_at_end(struct node* ptr, int data); // Function declaration
int main(){
    struct node *head=malloc(sizeof(struct node));
    head->data=45;
    head->link=NULL;
    struct node *ptr=head;
    ptr=add_at_end(ptr,46);
    ptr=add_at_end(ptr,47);
    ptr=add_at_end(ptr,48);
    ptr=head;
    while(ptr!=NULL){
        printf("%d ",ptr->data);
        ptr=ptr->link;
    }
    return 0;
}

struct node* add_at_end(struct node* ptr,int data){
    struct node *temp=malloc(sizeof(struct node));
    temp->data=data;
    temp->link=NULL;
    while(ptr->link != NULL){
        ptr=ptr->link;
    }
    ptr->link=temp;
    return temp;
}*/