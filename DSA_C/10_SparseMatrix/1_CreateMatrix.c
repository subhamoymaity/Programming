#include<stdio.h>
#include<stdlib.h>
struct element{
    int i;
    int j;
    int x;
};
struct sprase{
    int m;
    int n;
    int num;
    struct element *ele;
};
void create(struct sprase*s){
    printf("Enter dimention:");
    scanf("%d%d",&s->m,&s->n);
    printf("Number of non zero Element:");
    scanf("%d",&s->num);
    s->ele=(struct element*)malloc(s->num*sizeof(struct element));
    printf("Enter non zero element:");
    for(int i=0;i<s->num;i++){
        scanf("%d%d%d",&s->ele[i].i,&s->ele[i].j,&s->ele[i].x);
    }
}
void display(struct sprase s){
    int i,j,k=0;
    for(i=0;i<s.m;i++){
        for(j=0;j<s.n;j++){
            if(i==s.ele[k].i && j==s.ele[k].j){
                printf("%d ",s.ele[k].x);
                k++;
            }
            else{
                printf("0 ");
            }
        }
        printf("\n");
    }
}

int main(){
    struct sprase s;
    create(&s);
    display(s);
}
