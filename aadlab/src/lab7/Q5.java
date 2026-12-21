package lab7;

class Q5 {

    static int[][] adj = new int[5][5];
    static int[] count = new int[5];

    // Method to add an edge
    static void addEdge(int u, int v) {

        adj[u][count[u]] = v;
        count[u]++;

        adj[v][count[v]] = u;
        count[v]++;
    }

    static void display() {

        System.out.println("Adjacency List:");

        for (int i = 0; i < 5; i++) {

            System.out.print(i + " -> ");

            for (int j = 0; j < count[i]; j++) {
                System.out.print(adj[i][j] + " ");
            }

            System.out.println();
        }
    }

    public static void main(String[] args) {

        // Add initial edges
        addEdge(0, 1);
        addEdge(0, 2);
        addEdge(1, 2);

        System.out.println("Before Adding Edge:");
        display();

        // Add new edge
        addEdge(1, 3);

        System.out.println("\nAfter Adding Edge:");
        display();
    }
}
