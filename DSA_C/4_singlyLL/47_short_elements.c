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


void sort_elements(struct node* head) {
    struct node* ptr = head;
    int n = 0; // Variable to store the number of elements in the linked list
    while (ptr != NULL) {
        n++;
        ptr = ptr->link;
    }
    
    int* arr = (int*)malloc(n * sizeof(int)); // Dynamic array to store elements
    if (arr == NULL) {
        printf("Memory allocation failed\n");
        return;
    }
    
    ptr = head;
    int i = 0;
    while (ptr != NULL) {
        arr[i++] = ptr->data;
        ptr = ptr->link;
    }
    
    // Sorting the array (using bubble sort in this case)
    for (i = 0; i < n - 1; i++) {
        for (int j = 0; j < n - i - 1; j++) {
            if (arr[j] > arr[j + 1]) {
                int temp = arr[j];
                arr[j] = arr[j + 1];
                arr[j + 1] = temp;
            }
        }
    }
    
    printf("List in ascending order: ");
    for (i = 0; i < n; i++) {
        printf("%d ", arr[i]);
    }
    printf("\n");
    
    free(arr); // Freeing dynamically allocated memory
}

int main() {
    struct node* head = NULL;
    head = add_end(head, 14);
    head = add_end(head, 11);
    head = add_end(head, 12);
    head = add_end(head, 13);

    printf("Original linked list: ");
    print(head);

    sort_elements(head);

    return 0;
}
