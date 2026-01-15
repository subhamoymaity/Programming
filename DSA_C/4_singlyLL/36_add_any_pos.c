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

void add_at_pos(int data, int pos, struct node **head) {
    struct node *ptr = *head;
    struct node *ptr2 = malloc(sizeof(struct node));
    ptr2->data = data;
    ptr2->link = NULL;

    if (pos == 1) {
        ptr2->link = *head;
        *head = ptr2;
        return;
    }
    pos--;
while(pos!=1){
            ptr=ptr->link;
            pos--;
        }
        ptr2->link= ptr->link;
        ptr->link=ptr2;
}
/*
for (int i = 1; i < pos-1; i++) {
        if (ptr == NULL) {
            printf("Position is out of bounds\n");
            return;
        }
        ptr = ptr->link;
    }

    ptr2->link = ptr->link;
    ptr->link = ptr2;
*/

int main() {
    struct node *head = malloc(sizeof(struct node));
    head->data = 10;
    head->link = NULL;
    struct node *ptr = head;
    ptr = add_at_end(ptr, 12);
    ptr = add_at_end(ptr, 13);
    ptr = add_at_end(ptr, 14);

    int data , pos;
    printf("Enter the data: ");
    scanf("%d",&data);
    printf("Enter the position: ");
    scanf("%d",&pos);
    add_at_pos(data, pos, &head);

    ptr = head;
    while (ptr != NULL) {
        printf("%d ", ptr->data);
        ptr = ptr->link;
    }

    return 0;
}





