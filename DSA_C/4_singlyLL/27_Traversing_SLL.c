#include <stdio.h>
#include <stdlib.h>

struct Node
{
    int data;
    struct Node *link;
};

void count_of_node(struct Node *head)
{
    int count = 0;
    if (head == NULL)
    {
        printf("Linked list is empty");
    }
    struct Node *ptr = NULL;
    ptr = head;
    while (ptr != NULL)
    {
        count++;
        ptr = ptr->link;
    }
    printf(" Using Traversal number of code is %d\n", count);
}

void print_data(struct Node *head)
{
    if (head == NULL)
    {
        printf("Linked list is empty");
    }
    struct Node *ptr = NULL;
    ptr = head;
    printf("Avilable data in each node are: \n");
    while (ptr != NULL)
    {
        printf("%d ", ptr->data);
        ptr = ptr->link;
    }
}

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

    count_of_node(head);
    print_data(head);

    // current=(struct Node *)malloc(sizeof(struct Node));
    // Here we reusing the  "current"
    // current->data=47;
    // current->link=NULL;
    // head->link->link=current1;

    return 0;
}
