#include <stdio.h>
#include<stdlib.h>
struct node{
    int data;
    struct node*link;
};
void print(struct node* head){
    struct node*temp=head;
    while(temp!=NULL){
        printf("%d ",temp->data);
        temp=temp->link;
    }
}
struct node*add_end(struct node*head,int data){
    struct node*temp=malloc(sizeof(struct node));
    temp->data=data;
    temp->link=NULL;
    struct node*ptr=head;
    while(ptr->link!=NULL){
        ptr=ptr->link;
    }
    ptr->link=temp;
    return head;
}

int find_max(struct node*head){
if(head==NULL){
    printf("LL is empty.");
    return -1;
}
int max=head->data;
struct node*temp=head->link;
while(temp!=NULL){
        if(temp->data > max){
            max=temp->data;
        }
    temp=temp->link;
    }
    return max;
}

int main(){
    struct node*head=malloc(sizeof(struct node));
    head->data=14;
    head->link=NULL;
    head=add_end(head,11);
    head=add_end(head,12);
    head=add_end(head,13);
    print(head);
    printf("\n");
    int max_value=find_max(head);
    if(max_value!=-1){
        printf("Max element is..%d ",max_value);
    }
    return 0;
}
