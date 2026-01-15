#include <stdio.h>

int p[20];
int cost[20][20];
int paranthesis[20][20];

int mcm(int i, int j) {
    int r,k,min = 9999,pp;

    if (i == j) {
        return 0;
    } else {
        for (k=i; k<j; k++) {
            r = mcm(i,k) + mcm(k+1,j) + (p[i-1] * p[k] * p[j]);

            if (r<min)
                min=r;
                pp=k;
        }
    }
    cost[i][j]=min;
    paranthesis[i][j]=pp;
    return min;
}

int main() {

    int n, i, j, r;
    // for(i=0;i<20;i++){
    //     for(j=0;j<20;j++){
    //         cost[i][j]=-1;
    //         paranthesis[i][j]=-1;
    //     }
    // }
    printf("Enter the number of matrix: ");
    scanf("%d", &n);

    printf("Enter the dimensions of the matrices: ");
    for (i = 0; i <= n; i++) {
        scanf("%d", &p[i]);
    }
    i = 1;
    j = n;
    int min = mcm(i, j);
    printf("Minimum multiplication required: %d\n", min);
    printf("COST MATRIX...\n");
    for(i=0;i<=n;i++){
        for(j=0;j<=n;j++){
            printf("%d  ",cost[i][j]);
        }
        printf("\n");
    }
    printf("PARENTHISIS MATRIX...\n");
    for(i=0;i<=n;i++){
        for(j=0;j<=n;j++){
            printf("%d  ",paranthesis[i][j]);
        }
        printf("\n");
    }

    return 0;
}
