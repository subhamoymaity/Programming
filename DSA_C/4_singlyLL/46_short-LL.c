#include <stdio.h>
#include <stdlib.h>

struct node {
    int data;
    struct node* link;
};

void print(struct node* head) {
    struct node* temp = head;
    while (temp != NULL) {
        printf("%d ", temp->data);
        temp = temp->link;
    }
    printf("\n");
}

struct node* add_end(struct node* head, int data) {
    struct node* temp = malloc(sizeof(struct node));
    temp->data = data;
    temp->link = NULL;
    if (head == NULL) {
        return temp;
    }
    struct node* ptr = head;
    while (ptr->link != NULL) {
        ptr = ptr->link;
    }
    ptr->link = temp;
    return head;
}

struct node* sort_linked_list(struct node* head) {
    if (head == NULL || head->link == NULL) {
        return head; // Already sorted or empty list
    }
    
    struct node* sorted = NULL;
    struct node* current = head;
    
    while (current != NULL) {
        struct node* next = current->link;
        
        if (sorted == NULL || sorted->data >= current->data) {
            current->link = sorted;
            sorted = current;
        } else {
            struct node* search = sorted;
            while (search->link != NULL && search->link->data < current->data) {
                search = search->link;
            }
            current->link = search->link;
            search->link = current;
        }
        
        current = next;
    }
    
    return sorted;
}

int main() {
    struct node* head = NULL;
    head = add_end(head, 14);
    head = add_end(head, 11);
    head = add_end(head, 12);
    head = add_end(head, 13);
    
    printf("Original linked list: ");
    print(head);
    
    head = sort_linked_list(head);
    
    printf("Sorted linked list: ");
    print(head);
    
    return 0;
}
