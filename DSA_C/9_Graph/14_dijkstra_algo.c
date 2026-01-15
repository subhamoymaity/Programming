#include<stdio.h>
int adj[7][7],n;
int visited[]={0,0,0,0,0,0,0};
int leb[]={99,99,99,99,99,99,99};
int main(){
    int st,goal,i,j,min,loc,k;
    printf("Enter the starting vertex: ");
    scanf("%d",&st);
    printf("Enter the goal vertex: ");
    scanf("%d",&goal);
    printf("Enter the adjecency Matrix: \n");
    for(i=0;i<7;i++){
        for(j=0;j<7;j++){
            scanf("%d",&adj[i][j]);
        }
    }
    leb[st] = 0;
    for(k=0;k<7;k++){
        min=99;
        for(i=0;i<7;i++){
            if(visited[i]==0 && leb[i]<min){
                min=leb[i];
                loc=i;
            }
        }
        visited[loc]=1;
        if(loc==goal){
            printf("The path with lowest cost from start to goal vertex: %d ", leb[loc]);
             break;
        }
        for(i=0;i<7;i++){
            if(leb[loc]+adj[loc][i]<leb[i] && visited[i]==0)
                leb[i]=leb[loc]+adj[loc][i];
        }
    }
        return 0;
    }

/*
input adjecency
0  1  4  99 99 99 99
1  0  4  2  7  99 99
4  4  0  3  5  99 99
99 2  3  0  4  6  8
99 7  5  4  0  1  99
99 99 99 6  1  0  1
99 99 99 8  99 1  0
*/
