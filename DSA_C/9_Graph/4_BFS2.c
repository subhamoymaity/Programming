#include <stdio.h>
#include <stdlib.h>

// Define maximum number of vertices in the graph
#define MAX_VERTICES 7

// Global adjacency matrix
int adjMatrix[MAX_VERTICES][MAX_VERTICES];

// Function to initialize the adjacency matrix
void initMatrix(int vertices) {
    for (int i = 0; i < vertices; i++) {
        for (int j = 0; j < vertices; j++) {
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

struct queue
{
    int size;
    int f;
    int r;
    int* arr;
};

int isEmpty(struct queue *q){
    if(q->r==q->f){
        return 1;
    }
    return 0;
}

int isFull(struct queue *q){
    if(q->r==q->size-1){
        return 1;
    }
    return 0;
}

void enqueue(struct queue *q, int val){
    if(isFull(q)){
        printf("This Queue is full\n");
    }
    else{
        q->r++;
        q->arr[q->r] = val;
        // printf("Enqued element: %d\n", val);
    }
}

int dequeue(struct queue *q){
    int a = -1;
    if(isEmpty(q)){
        printf("This Queue is empty\n");
    }
    else{
        q->f++;
        a = q->arr[q->f]; 
    }
    return a;
}

int main() {
    // Initializing Queue (Array Implementation)
    struct queue q;
    q.size = 400;
    q.f = q.r = 0;
    q.arr = (int*) malloc(q.size*sizeof(int));
    
    // BFS Implementation 
    int vertices, edges;
    printf("Enter the number of vertices: ");
    scanf("%d", &vertices);
    printf("Enter the number of edges: ");
    scanf("%d", &edges);

    // Initialize adjacency matrix
    initMatrix(vertices);

    // Add edges
    printf("Enter the edges (format: u v):\n");
    for (int i = 0; i < edges; i++) {
        int u, v;
        scanf("%d %d", &u, &v);
        addEdge(u, v);
    }


    // Print adjacency matrix
    printMatrix(vertices);

    // BFS Algorithm
    int startVertex;
    printf("Enter the starting vertex for BFS traversal: ");
    scanf("%d", &startVertex);

    int visited[MAX_VERTICES] = {0}; // Initialize all vertices as unvisited
    visited[startVertex] = 1; // Mark the start vertex as visited
    enqueue(&q, startVertex); // Enqueue startVertex for exploration

    printf("BFS Traversal starting from vertex %d: ", startVertex);
    while (!isEmpty(&q)) {
        int vertex = dequeue(&q);
        printf("%d ", vertex);
        for (int j = 0; j < vertices; j++) {
            if (adjMatrix[vertex][j] == 1 && visited[j] == 0) {
                visited[j] = 1; // Mark vertex as visited
                enqueue(&q, j); // Enqueue vertex for exploration
            }
        }
    }

    // Free dynamically allocated memory
    free(q.arr);

    return 0;
}
