#include<stdio.h>
#include<stdlib.h>
struct node{
    int data;
    struct node*left;
    struct node* right;
};
struct node*createNode(int data){
    struct node*temp=(struct node*)malloc(sizeof(struct node));
    temp->data=data;
    temp->left=NULL;
    temp->right=NULL;
    return temp;
}
/*
struct node*search(struct node*root,int key){
    if(root==NULL){
        return NULL;
    }
    if(key==root->data){
        return root;
    }
    else if(key<root->data){
        return search(root->left,key);
    }
    else{
        return search(root->right,key);
    }
}
*/
struct node*search2(struct node*root,int key){
    while(root!=NULL){
        if(key==root->data){
        return root;
        }
        else if(key<root->data){
            root=root->left;
        }
        else{
            root=root->right;
        }
    } 
    return NULL;
}

int main(){
    struct node*p=createNode(5);
    struct node*p1=createNode(3);
    struct node*p2=createNode(6);
    struct node*p3=createNode(1);
    struct node*p4=createNode(4);
/*    Tree looks like..
            5
           / \  
          3   6
         / \
        1  4 
*/  
p->left=p1;
p->right=p2;
p1->left=p3;
p1->right=p4; 
   
int data;
struct node*n=NULL;
printf("Enter the data:");
scanf("%d",&data);
n=search2(p,data);
if(n!=NULL){
    printf("found: %d",n->data);
}
else{
    printf("no data found.");
}
    return 0;
}