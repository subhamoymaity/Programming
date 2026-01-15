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
    printf("Print the main Matrix.\n");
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
struct sprase*add(struct sprase*s1,struct sprase*s2){
    struct sprase*sum=(struct sprase*)malloc(sizeof(struct sprase));
    int i,j,k;
    i=j=k=0;
//this line create array for storing all non zero elements.
    sum->ele=(struct element*)malloc((s1->num + s2->num)*sizeof(struct element));
    while(i<s1->num && j<s2->num){
        if(s1->ele[i].i < s2->ele[j].i){
            sum->ele[k++]=s1->ele[i++];
        }
        else if(s1->ele[i].i > s2->ele[j].i){
            sum->ele[k++]=s2->ele[j++];
        }
        else{
            if(s1->ele[i].j < s2->ele[j].j){
            sum->ele[k++]=s1->ele[i++];
            }
            else if(s1->ele[i].j > s2->ele[j].j){
                sum->ele[k++]=s2->ele[j++];
            }
            else{ //Both row & column no are matching
                sum->ele[k] = s1->ele[i++];
                sum->ele[k++].x += s2->ele[j++].x;
            }
        }
    }
    //Coppy rest of the element from the remaining matrix
    //It can be first or second matrix
    for(;i<s1->num;i++){
        sum->ele[k++] = s1->ele[i];
    }
    for(;j<s2->num;j++){
        sum->ele[k++] = s2->ele[j];
    }
    sum->m=s1->m;
    sum->n=s1->n;
    sum->num=k;
    return sum;
}

int main(){
    struct sprase s1,s2,*s3;
    create(&s1);
    create(&s2);
    s3=add(&s1,&s2);
    printf("First Matrix.\n");
    display(s1);
    printf("Second Matrix.\n");
    display(s2);
    printf("Sum Matrix.\n");
    display(*s3);
    return 0;
}