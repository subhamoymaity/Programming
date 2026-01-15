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
// void sorting(struct node*head){
//     struct node*ptr,*cpt;
//     ptr=head;
//     while(ptr->link!=NULL){
//         cpt=ptr->link;
//         while(cpt!=NULL){
//             if(ptr->data>cpt->data){
//    // <.... swaping with out other variable.....>
//                 ptr->data=ptr->data+cpt->data;
//                 cpt->data=ptr->data-cpt->data;
//                 ptr->data=ptr->data-cpt->data;
//                 // temp=ptr->data;
//                 // ptr->data=cpt->data;
//                 // cpt->data=temp;
//             }
//             cpt=cpt->link;
//         }
//         ptr=ptr->link;
//     }
// }

//...........Other process.........
void sorting(struct node* head) {
    struct node *ptr, *cpt;
    int temp;
    for (ptr = head; ptr != NULL; ptr = ptr->link) {
        for (cpt = ptr->link; cpt != NULL; cpt = cpt->link) {
            if (ptr->data > cpt->data) {
                temp = ptr->data;
                ptr->data = cpt->data;
                cpt->data = temp;
            }
        }
    }
}

int main() {
    struct node* head = NULL;
    head = add_end(head, 14);
    head = add_end(head, 11);
    head = add_end(head, 12);
    head = add_end(head, 13);

    printf("Original linked list: ");
    print(head);
    sorting(head);
    print(head);
    return 0;
}
