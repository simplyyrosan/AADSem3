package lab7;

class MatrixToList {

    public static void main(String[] args) {

        int[][] matrix = {
            {0, 1, 1, 0},
            {1, 0, 1, 1},
            {1, 1, 0, 0},
            {0, 1, 0, 0}
        };

        int n = matrix.length;

        int[][] adj = new int[n][n];
        int[] count = new int[n];

        // Convert matrix to adjacency list
        for (int i = 0; i < n; i++) {

            for (int j = 0; j < n; j++) {

                if (matrix[i][j] == 1) {

                    adj[i][count[i]] = j;
                    count[i]++;
                }
            }
        }

        // Display adjacency list
        System.out.println("Adjacency List:");

        for (int i = 0; i < n; i++) {

            System.out.print(i + " -> ");

            for (int j = 0; j < count[i]; j++) {
                System.out.print(adj[i][j] + " ");
            }

            System.out.println();
        }
    }
}
