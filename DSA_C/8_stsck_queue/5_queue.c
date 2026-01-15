#include<stdio.h>
#include<stdlib.h>
 
struct queue{
    int size;
    int f;
    int r;
    int* arr;
};
 

int isEmpty(struct queue *q){
    if(q->f==q->r){
        return 1;
    }
    return 0;
}
 
int isFull(struct queue *q){
    if(q->r==q->size-1){
        return 1;
    }
    return 0;
}
 
void enqueue(struct queue *q, int val){
    if(isFull(q)){
        printf("This Queue is full.\n");
    }
    else{
        q->r++;
        q->arr[q->r] = val;
        printf("Enqued element: %d\n", val);
    }
}
 
int dequeue(struct queue *q){
    int a = -1;
    if(isEmpty(q)){
        printf("This Queue is empty\n");
    }
    else{
        q->f++;
        a = q->arr[q->f]; 
    }
    return a;
}

    void show(struct queue *q) {
    if (isEmpty(q)) {
        printf("Queue is empty\n");
    }
    else {
        printf("Queue elements: ");
        for (int i = q->f+1; i <= q->r; i++) { //front=f+1
            printf("%d ", q->arr[i]);
        }
        printf("\n");
    }
}
int main(){
    struct queue q;
    q.size =5;
    q.f = q.r = 0;   //can write here (-1) also
    q.arr = (int*) malloc(q.size*sizeof(int));
    
    enqueue(&q,11);
    enqueue(&q,12);
    enqueue(&q,13);

    show(&q);

    // Dequeue elements
    int dequeuedValue = dequeue(&q);
    printf("Dequeued element: %d\n", dequeuedValue);

    dequeuedValue = dequeue(&q);
    printf("Dequeued element: %d\n", dequeuedValue);
    // Print the queue after dequeuing
    show(&q);

    if(isEmpty(&q)){
        printf("Queue is empty\n");
    }
    if(isFull(&q)){
        printf("Queue is full\n");
    }
 
    return 0;
}

