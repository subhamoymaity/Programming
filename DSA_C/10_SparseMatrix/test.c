#include<stdio.h>
#include<stdlib.h>
struct term{
    int coef;
    int exp;
};
struct poly{
    int n;
    struct term*t;
};
void create(struct poly*p){
    printf("enter the term:");
    scanf("%d",&p->n);
    p->t=(struct term*)malloc(p->n*sizeof(struct term));
    printf("Enter the (coef : exp): ");
    for(int i=0;i<p->n;i++){
        scanf("%d%d",&p->t[i].coef,&p->t[i].exp);
    }
}
void display(struct poly p){
    for(int i=0;i<p.n;i++){
        printf("%dx^%d  ",p.t[i].coef,p.t[i].exp);
    }
    printf("\n");
}
// struct poly*add(struct poly*p1,struct poly*p2){
//     int i,j,k;
//     i=j=k=0;
//     struct poly*sum;
//     sum=(struct poly*)(malloc(sizeof(struct poly)));
//     sum->t=(struct term*)malloc((p1->n+p2->n)*sizeof(struct term));
//     while(i<p1->n && j<p2->n){
//         if(p1->t[i].exp > p2->t[j].exp){
//             sum->t[k].exp=p1->t[i].exp;
//             i++;
//         }
//         else if (p1->t[i].exp < p2->t[j].exp){
//             sum->t[k].exp=p2->t[j].exp;
//             j++;
//         }
//         else{
//             sum->t[k].exp=p1->t[i].exp;
//             sum->t[k].coef=p1->t[i].coef + p2->t[j].coef;
//             i++;
//             j++;
//         }
//         k++;
//     }
//     while(i<p1->n){
//         sum->t[k++]=p1->t[i++];
//     }
//     while(j<p2->n){
//         sum->t[k++]=p2->t[j++];
//     }
//     sum->n=k;
//     return sum;
// }
struct poly*add(struct poly*p1,struct poly*p2){
    int i,j,k;
    i=j=k=0;
    struct poly*sum;
    sum=(struct poly*)malloc(sizeof(struct poly));
    sum->t=(struct term*)malloc((p1->n+p2->n)*sizeof(struct term));

    while (i < p1->n && j < p2->n) {
        if (p1->t[i].exp > p2->t[j].exp) {
            sum->t[k] = p1->t[i];
            i++;
        } else if (p1->t[i].exp < p2->t[j].exp) {
            sum->t[k] = p2->t[j];
            j++;
        } else {
            sum->t[k].exp = p1->t[i].exp;
            sum->t[k].coef = p1->t[i].coef + p2->t[j].coef;
            i++;
            j++;
        }
        k++;
    }
    // for(;i<p1->n;i++){
    //     sum->t[k++]=p1->t[i];
    // }
    // for(;j<p2->n;j++){
    //     sum->t[k++]=p2->t[j];
    // }
    while (i < p1->n) {
        sum->t[k++] = p1->t[i++];
    }
    while (j < p2->n) {
        sum->t[k++] = p2->t[j++];
    }
    sum->n=k;
    return sum;
}

int main(){
    struct poly p1,p2,*p3;
    create (&p1);
    create (&p2);
    p3=add(&p1,&p2);
    display(p1);
    printf("\n");
    display(p2);
    printf("\n");
    display(*p3);

    free(p1.t);
    free(p2.t);
    free(p3->t);
    free(p3);
    return 0;
}