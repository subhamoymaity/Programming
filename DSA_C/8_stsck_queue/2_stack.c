#include <stdio.h>
#include <stdlib.h>

struct stack
{
    int size;
    int top;
    int *arr;
};

int isEmpty(struct stack *ptr)
{
    return (ptr->top == -1) ? 1 : 0;
}

int isFull(struct stack *ptr)
{
    return (ptr->top == ptr->size - 1) ? 1 : 0;
}

void push(struct stack *ptr, int value)
{
    if (isFull(ptr))
    {
        printf("Stack Overflow. Cannot push %d onto the stack.\n", value);
    }
    else
    {
        ptr->top++;
        ptr->arr[ptr->top] = value; // ptr->top//index of the top element in the stack.
        printf("Pushed %d onto the stack. Top is now at index %d.\n", value, ptr->top);
    }
}

void pop(struct stack *ptr)
{
    if (isEmpty(ptr))
    {
        printf("Stack Underflow. Cannot pop from an empty stack.\n");
    }
    else
    {
        int poppedValue = ptr->arr[ptr->top];
        printf("Popped %d from the stack. Top is now at index %d.\n", poppedValue, ptr->top);
        ptr->top--;
    }
}

int main()
{

    struct stack *s = (struct stack *)malloc(sizeof(struct stack));

    // Get the size from the user or some other source
    printf("Enter the size of the stack: ");
    scanf("%d", &(s->size));
    s->top = -1;
    s->arr = (int *)malloc(s->size * sizeof(int));


    // struct stack *s = (struct stack *)malloc(sizeof(struct stack));
    // s->size = 5; 
    // s->top = -1;
    // s->arr = (int *)malloc(s->size * sizeof(int));

    // Pushing elements
    
    push(s, 8);
    push(s, 10);
    push(s, 15);
    push(s, 16);
    push(s, 15);
    push(s, 16);

    // Popping elements
    pop(s);
    pop(s);
    pop(s);

    
    free(s);
    free(s->arr);

    return 0;
}

