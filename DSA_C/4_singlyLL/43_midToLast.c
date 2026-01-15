#include <stdio.h>
#include <stdlib.h>

struct node {
    int data;
    struct node *link;
};

struct node *add_at_end(struct node *ptr, int data) {
    struct node *temp = malloc(sizeof(struct node));
    temp->data = data;
    temp->link = NULL;
    ptr->link = temp;
    return temp;
}

struct node* add_at_pos(int data, int pos, struct node *head) {
    struct node *ptr = head;
    struct node *ptr2 = malloc(sizeof(struct node));
    ptr2->data = data;
    ptr2->link = NULL;

    if (pos == 1) {
        ptr2->link = head;
        head = ptr2;
        return head;
    }

    for (int i = 1; i < pos - 1; i++) {
        if (ptr == NULL) {
            printf("Position is out of bounds\n");
            return head;
        }
        ptr = ptr->link;
    }

    ptr2->link = ptr->link;
    ptr->link = ptr2;
    head = ptr2;
    return head;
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
//When fast reaches the end of the list or NULL, slow will be at the middle of the list.
    printf("Elements from the middle to the end: \n");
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
    struct node *ptr = head;
    ptr = add_at_end(ptr, 11);
    ptr = add_at_end(ptr, 12);
    ptr = add_at_end(ptr, 14);
    ptr = add_at_end(ptr, 15);
    ptr = add_at_end(ptr, 16);
    int data = 13, pos = 4;
    add_at_pos(data, pos, head);
    ptr = head;
    printf("print the data before ptinting middle to last\n");
    while (ptr != NULL) {
        printf("%d ", ptr->data);
        ptr = ptr->link;
    }
    printf("\nprint the data middle to last...\n");
    print_from_middle(head);
    return 0;
}