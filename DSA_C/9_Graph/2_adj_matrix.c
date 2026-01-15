#include <stdio.h>

// Define maximum number of vertices in the graph
int  MAX_VERTICES =5 ;

// Global adjacency matrix
int adjMatrix[5][5];

// Function to initialize the adjacency matrix
void initMatrix() {
    for (int i = 0; i < MAX_VERTICES; i++) {
        for (int j = 0; j < MAX_VERTICES; j++) {
            adjMatrix[i][j] = 0; // Initialize all elements to 0
        }
    }
}

// Function to add an edge between vertices u and v
void addEdge(int u, int v) {
    adjMatrix[u][v] = 1; // Edge from u to v
    adjMatrix[v][u] = 1; // Edge from v to u (for undirected graph)
}

// Function to print the adjacency matrix
void printMatrix(int vertices) {
    printf("Adjacency Matrix:\n");
    for (int i = 0; i < vertices; i++) {
        for (int j = 0; j < vertices; j++) {
            printf("%d ", adjMatrix[i][j]);
        }
        printf("\n");
    }
}

// Function to print the row for vertex u
void printRow(int u, int vertices) {
    printf("Row for vertex %d: ", u);
    for (int j = 0; j < vertices; j++) {
        printf("%d ", adjMatrix[u][j]);
    }
    printf("\n");
}

int main() {
    int vertices, edges;
    printf("Enter the number of vertices: ");
    scanf("%d", &vertices);
    printf("Enter the number of edges: ");
    scanf("%d", &edges);

    // Initialize adjacency matrix
    initMatrix();

    // Add edges
    printf("Enter the edges (format: u v):\n");
    for (int i = 0; i < edges; i++) {
        int u, v;
        scanf("%d %d", &u, &v);
        addEdge(u, v);
    }

    // Print adjacency matrix
    printMatrix(vertices);

    // Get row for a vertex
    int u;
    printf("Enter the vertex to get its row: ");
    scanf("%d", &u);
    if (u >= 0 && u < vertices) {
        printRow(u, vertices);
    } else {
        printf("Invalid vertex\n");
    }

    return 0;
}