#include <stdio.h>
#include <stdlib.h>

struct queue {
    int size;
    int f;
    int r;
    int *arr;
};

int isempty(struct queue *q){
    if(q->f==q->r){
        return 1;
    }
    else {
        return 0;
    }
}
int isfull(struct queue *q){
    if(q->r==q->size-1){
        return 1;
    }
    else {
        return 0;
    }
}
void enqueue(struct queue *q,int val){
    if(isfull(q)){
        printf("Queue is full.\n");
    }
    else{
        q->r++;
        q->arr[q->r]=val;
        printf("Enqueud Element %d  .\n",val);
    }
}
int dequeue(struct queue *q){
    if(isempty(q)){
        printf("Queue is empty.\n");
    }
    else{
        q->f++;
        int val=q->arr[q->f];
        printf("dequeud Element %d  .",val);
        return val;
    }
}
void print(struct queue *q){
    printf("Print the Element. \n");
    for(int i=q->f+1;i<=q->r;i++){
        printf("%d  ",q->arr[i]);
    }
    printf("\n");
}
int main(){
    int val;
    struct queue ptr;
    ptr.size=5;
    ptr.f=ptr.r=-1;
    ptr.arr=(int*)malloc(ptr.size * sizeof(int));

    while(1){
        printf("1. menue.\n");
        printf("2. Enqueue.\n");
        printf("3. Dequeue.\n");
        printf("4. Print Eueue.\n");
        printf("5. Exit.\n");
        printf("6. Enter Your choice.  ");
        int ch;
        scanf("%d",&ch);
        switch(ch){
            case 1:
            printf("Print the data to be enqueued.");
            scanf("%d",&val);
            printf("\n");
            enqueue(&ptr,val);
            break;

            case 2:
           dequeue(&ptr);
            break;

            case 3:
            print(&ptr);
            break;

            case 4:
            print(&ptr);
            break;

            case 5:
            exit(0);
            
            default:
            printf("Invalid voice.\n");
            
        }
    }
}