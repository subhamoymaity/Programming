#include<stdio.h>

int main() {
    int puzzle[16], i, j, count = 0, x = 0;  //count means invvertion count
    int shade[] = {0, 1, 0, 1, 1, 0, 1, 0, 0, 1, 0, 1, 1, 0, 1, 0};

    printf("Enter puzzle elements: \n");
    for(i = 0; i < 16; i++) {
        scanf("%d", &puzzle[i]);
    }

    for(i = 0; i < 16; i++) {
        for(j = i + 1; j < 16; j++) {
            if(puzzle[i] > puzzle[j]) {
                count++;
            }  
        }
        if(puzzle[i] == 16 && shade[i] == 1) {
                x = 1;
            }
    }

    if((count + x) % 2 == 0) {
        printf("Solvable\n");
    } else {
        printf("Unsolvable\n");
    }

    return 0;
}
