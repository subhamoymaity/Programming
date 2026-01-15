#include<stdio.h>
#include<stdlib.h>
struct node{
    int data;
    struct node*left;
    struct node*right;
};
struct node* createnode(int data){
    struct node*temp=malloc(sizeof(struct node));
    temp->data=data;
    temp->left=NULL;
    temp->right=NULL;
    return temp;
}
struct node*buildTree(struct node*root)
int data;
printf("Enter the data: ");
scanf("%d",data);
if(data==NULL){
    return NULL;
}
root=createnode(data);


int main(){
    struct node* root=NULL;

}
