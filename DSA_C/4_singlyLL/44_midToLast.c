#include <stdio.h>
#include <stdlib.h>

struct node {
    int data;
    struct node *prev;
    struct node *link;
};

struct node *add_at_end(struct node *ptr, int data) {
    struct node *temp = malloc(sizeof(struct node));
    temp->data = data;
    temp->link = NULL;
    temp->prev = ptr;
    ptr->link = temp;
    return temp;
}

void print_from_middle(struct node *head) {
    if (head == NULL) {
        printf("List is empty");
        return;
    }

    struct node *slow = head;
    struct node *fast = head;

    while (fast != NULL && fast->link != NULL) {
        slow = slow->link;
        fast = fast->link->link;
    }

    printf("Elements from the middle to the end: ");
    while (slow != NULL) {
        printf("%d ", slow->data);
        slow = slow->link;
    }
    printf("\n");
}

int main() {
    struct node *head = malloc(sizeof(struct node));
    head->data = 10;
    head->link = NULL;
    head->prev = NULL;
    struct node *ptr = head;
    ptr = add_at_end(ptr, 11);
    ptr = add_at_end(ptr, 12);
    ptr = add_at_end(ptr, 14);
    ptr = add_at_end(ptr, 15);
    ptr=head;
    printf("Before printing mid to Last..\n");
    while(ptr!=NULL){
        printf("%d ",ptr->data);
        ptr=ptr->link;
    }
     printf("\nAfter writing code..");
    print_from_middle(head);

    return 0;
}
