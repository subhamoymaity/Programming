
    }

    for(i = 0; i < 16; i++) {
        for(j = i + 1; j < 16; j++) {
            if(puzzle[i] > puzzle[j]) {
                count++;
            }  
        }
        if(puzzle[i] == 16 && shade[