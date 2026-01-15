#include<stdio.h>
#include<stdlib.h>
struct node{
    int data;
    struct node*left;
    struct node*right;
};
struct node*createNode(int data){
    struct node*temp=malloc(sizeof(struct node));
    temp->data=data;
    temp->left=NULL;
    temp->right=NULL;
    return temp;
}
void preorder(struct node*root){
    if(root!=NULL){
        printf("%d ",root->data);
        preorder(root->left);
        preorder(root->right);
    }
}
void postorder(struct node*root){
    if(root!=NULL){
        postorder(root->left);
        postorder(root->right);
        printf("%d ",root->data);
    }
}
void Inorder(struct node*root){
    if(root!=NULL){
        Inorder(root->left);
        printf("%d ",root->data);
        Inorder(root->right);
    }
}
int main(){
    struct node*p=createNode(4);
    struct node*p1=createNode(1);
    struct node*p2=createNode(6);
    struct node*p3=createNode(5);
    struct node*p4=createNode(2);
/*    Tree looks like..
            4
           / \  
          1   6
         / \
        5  2 
*/      
p->left=p1;
p->right=p2;
p1->left=p3;
p1->right=p4;
preorder(p);
printf("\n");
postorder(p);
printf("\n");
Inorder(p);
return 0;
}



/*
#include <stdio.h>
#include <stdlib.h>

struct Node {
    int data;
    struct Node* left;
    struct Node* right;
};

struct Node* createNode(int data) {
    struct Node* newNode = (struct Node*)malloc(sizeof(struct Node));
    newNode->data = data;
    newNode->left = NULL;
    newNode->right = NULL;
    return newNode;
}

struct Node* buildTree(struct Node* root) {
    int data;
    
    printf("Enter the data: ");
    scanf("%d", &data);

    if (data == -1) {
        return NULL;
    }

    root = createNode(data);

    printf("Enter data for inserting in left of %d: ", data);
    root->left = buildTree(root->left);

    printf("Enter data for inserting in right of %d: ", data);
    root->right = buildTree(root->right);

    return root;
}
void preorder(struct Node*root){
    if(root!=NULL){
        printf("%d ",root->data);
        preorder(root->left);
        preorder(root->right);
    }
}

int main() {
    struct Node* root = NULL;
    root = buildTree(root);
    preorder(root);

    return 0;
}
*/