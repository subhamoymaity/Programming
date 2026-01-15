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

int main() {
    struct node *head = malloc(sizeof(struct node));
    head->data = 10;
    head->link = NULL;
    struct node *ptr = head;
    int data;
    ptr = add_at_end(ptr, 11);
    ptr = add_at_end(ptr, 12);
    ptr = add_at_end(ptr, 13);
    ptr = head;

    int sum = 0;
    int count = 0;

    while (ptr != NULL) {
        printf("%d ", ptr->data);
        sum += ptr->data;
        count++;
        ptr = ptr->link;
    }

    if (count > 0) {
        double average = (double) sum / count;
        printf("\nAverage: %.3f\n", average);
    } else {
        printf("The linked list is empty.\n");
    }

    return 0;
}
