#include <stdio.h>

int n=5;
int p[]={5,4,6,2,7};
int m[5][5]={0};
int s[5][5]={0};

int mcm(int i, int j) {
    int r,k,min = 9999;

    if (i == j) {
        return 0;

    } else {
        for(int d=1;d<n-1;d++){
            for(int i=1;i<n-d;i++){
                j=i+d;
                for (k=i; k<j; k++) {
                    r = mcm(i,k) + mcm(k+1,j) + (p[i-1] * p[k] * p[j]);

                    if (r<min){
                        min=r;
                        s=[i][j]=k;
                    }
                }
                m=[i][j]=min;
            }
        
        }
    }
    return min;
}

int main() {
    int n, i, j, r;

    printf("Enter the number of orders: ");
    scanf("%d", &n);

    printf("Enter the dimensions of the matrices: ");
    for (i = 0; i < n; i++) {
        scanf("%d", &p[i]);
    }
    i = 1;
    j = n-1;
    int min = mcm(i, j);

    printf("Minimum multiplication required: %d\n", min);

    printf(m[i][j]);
    return 0;
}
