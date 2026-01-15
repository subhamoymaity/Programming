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
    if (ptr->top == -1){
        return 1;
    }
    else{
        return 0;
    }
}
 
int isFull(struct stack *ptr){
    if (ptr->top == ptr->size - 1){
        return 1;
    }
    else{
        return 0;
    }
}
 
int main()
{
    // struct stack s;
    // s.size = 80;
    // s.top = -1;
    // s.arr = (int *) malloc(s.size * sizeof(int));
  
    struct stack *s;
    s->size = 4;
    s->top = -1;
    s->arr = (int *)malloc(s->size * sizeof(int));

/*   // Pushing an element manually
    s->arr[0] = 81;
    s->top++;
    printf("%d  ",s->top);
*/
// Take input for the stack in a loop
    while (!isFull(s))
    {
        int data;
        printf("Enter data to push onto the stack (enter -1 to stop): \n");
        scanf("%d", &data);

        if (data == -1)
        {
            break; // Exit the loop if -1 is entered
        }

        // Push the data onto the stack
        s->top++;
        s->arr[s->top] = data;
    }

    // Check if stack is empty or full
    if (isEmpty(s))
    {
        printf("\nThe stack is empty");
    }
    else if (isFull(s))
    {
        printf("\nThe stack is Full");
    }
    else
    {
        printf("\nThe stack is not Full");
    }

    free(s->arr); // Free the memory allocated for the stack array
    free(s);      // Free the memory allocated for the stack structure

    return 0;
}
