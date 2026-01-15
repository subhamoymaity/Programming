//creating a node in c in Single linked list
#include <stdio.h>
#include <stdlib.h>

struct Node{
int data;
struct Node *link;
};

int main(){
    //struct Node *head=NULL;
    //head=(struct Node *)malloc(sizeof(struct Node));

    struct Node *head=(struct Node *)malloc(sizeof(struct Node));

    head->data=45;
    head->link=NULL;
    printf("%d\n",head->data);
    return 0;
}



/*#include <stdio.h>
#include <stdlib.h>

struct Node
{
    int data;
    struct Node *link;
};

int main()
{
    struct Node *head = (struct Node *)malloc(sizeof(struct Node));
    head->data = 45;
    head->link = NULL;

    struct Node *current = (struct Node *)malloc(sizeof(struct Node));
    current->data = 46;
    current->link = NULL;
    head->link = current;

    struct Node *current1 = (struct Node *)malloc(sizeof(struct Node));
    current1->data = 47;
    current1->link = NULL;
    current->link = current1;
    

    // current=(struct Node *)malloc(sizeof(struct Node));
    // Here we reusing the  "current"
    // current->data=47;
    // current->link=NULL;
    // head->link->link=current;

    return 0;
}
*/




