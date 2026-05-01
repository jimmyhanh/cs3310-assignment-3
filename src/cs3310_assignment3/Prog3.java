package cs3310_assignment3;

/**************************************************************/
/* Hung Anh Ho                                                 */
/* Login ID: 018189015                                         */
/* CS 3310, Spring 2026                                        */
/* Programming Assignment 3                                    */
/* Optimal Path Cost using Dynamic Programming                 */
/**************************************************************/

import java.io.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Prog3 {
    // Line separator constant
    private static final String DECORATOR = "----------------------------------------";

    /**************************************************************/
    /* Method: main */
    /* Purpose: Entry point; display banner, menu, and dispatch */
    /* Parameters: */
    /* String[] args - command-line arguments (unused) */
    /* Returns: void */
    /**************************************************************/
    public static void main(String[] args) throws IOException {
        System.out.println("\tCS 3310 - Programming Assignment 3");

        Scanner keyboard = new Scanner(System.in);

        do {
        	System.out.println("\tOptimal Path Cost using Dynamic Programming");
            System.out.println("\t" + DECORATOR);
            int option = Input.getInteger(
                    "\n\tEnter your option:"
                            + "\n\t 1. Test a file"
                            + "\n\t 2. Exit"
                            + "\n\n\tEnter your option: ");

            switch (option) {
                case 1: {
                    option1();

                    // Pause
                    System.out.println("\n\n\t...Enter any key to continue...");
                    keyboard.nextLine();
                    break;
                }
                case 2:
                    keyboard.close();
                    System.exit(0);
                    break;
            }
        } while (true);
    }

    /**************************************************************/
    /* Method: option1 */
    /* Purpose: Prompt for file, start/end vertices; read the */
    /* cost matrix; run DP; print initialized matrix, */
    /* optimal matrix, min cost, and path */
    /* Parameters: */
    /* void */
    /* Returns: void (prints results to console) */
    /**************************************************************/
    public static void option1() throws IOException {
        String filename = Input.getString("\tEnter a file name (inputA): ");

        // Open file
        File readFile = new File(filename);

        // Validate file existence
        while (!readFile.exists()) {
            System.out.println("\tThe file " + readFile + " is not found.");
            filename = Input.getString("\tEnter the correct file name: ");
            readFile = new File(filename);
        }

        try (Scanner text = new Scanner(readFile)) {
            // Read number of vertices
            int n = text.nextInt();

            // Build cost matrix (0-based indexing)
            // Diagonal = 0, lower triangle = -1, upper triangle = file values
            int[][] cost = new int[n][n];
            for (int i = 0; i < n; i++) {
                for (int j = 0; j < n; j++) {
                    if (i == j)
                        cost[i][j] = 0;
                    else
                        cost[i][j] = -1;
                }
            }

            // Read upper-triangular values from file
            for (int i = 0; i < n - 1; i++)
                for (int j = i + 1; j < n; j++)
                    cost[i][j] = text.nextInt();

            text.close();

            // Print initialized matrix
            System.out.println();
            printMatrix(cost, n, "Initialized Matrix:");

            // Prompt for start and end vertices (0-indexed, start < end)
            int start = Input.getInteger("\tEnter start vertex (0.." + (n - 1) + "): ", 0, n - 1);
            int end = Input.getInteger("\tEnter end   vertex (0.." + (n - 1) + "): ", 0, n - 1);

            while (start >= end) {
                System.out.println("\tERROR: Start vertex must be less than end vertex. Please re-enter.");
                start = Input.getInteger("\tEnter start vertex (0.." + (n - 1) + "): ", 0, n - 1);
                end = Input.getInteger("\tEnter end   vertex (0.." + (n - 1) + "): ", 0, n - 1);
            }

            // ---- Dynamic Programming ----
            // opt[i][j] = minimum cost to travel from vertex i to vertex j
            // next[i][j] = intermediate split vertex k that achieves opt[i][j],
            // or -1 if the direct edge (i -> j) is optimal
            int[][] opt = new int[n][n];
            int[][] next = new int[n][n];

            // Initialize opt as a copy of cost; next = -1 everywhere
            for (int i = 0; i < n; i++) {
                for (int j = 0; j < n; j++) {
                    opt[i][j] = cost[i][j];
                    next[i][j] = -1;
                }
            }

            // Apply recurrence by increasing gap length (j - i)
            // opt[i][j] = min( cost[i][j],
            // min over i < k < j of ( opt[i][k] + opt[k][j] ) )
            for (int gap = 2; gap < n; gap++) {
                for (int i = 0; i + gap < n; i++) {
                    int j = i + gap;

                    for (int k = i + 1; k < j; k++) {
                        int via = opt[i][k] + opt[k][j];
                        if (via < opt[i][j]) {
                            opt[i][j] = via;
                            next[i][j] = k;
                        }
                    }
                }
            }

            // Print optimal cost matrix
            printMatrix(opt, n, "Optimal Cost Matrix:");

            // Print minimum cost and reconstructed path
            System.out.println("\tMin Cost: " + opt[start][end]);
            System.out.print("\tPath: ");
            List<Integer> path = new ArrayList<>();
            path.add(start);
            buildPath(next, start, end, path);

            for (int i = 0; i < path.size(); i++) {
                if (i > 0)
                    System.out.print(" => ");
                System.out.print(path.get(i));
            }
            System.out.println();
        } catch (FileNotFoundException ex) {
            System.out.println("\tUnable to read file: " + ex.getMessage());
        }
    }

    /**************************************************************/
    /* Method: buildPath */
    /* Purpose: Recursively reconstruct the optimal path from */
    /* vertex i to vertex j using the next[][] table */
    /* Parameters: */
    /* int[][] next - split vertex table produced by DP */
    /* int i - current start vertex */
    /* int j - current end vertex */
    /* List<Integer> path - accumulates the vertex sequence */
    /* Returns: void (appends vertices to path in order) */
    /**************************************************************/
    private static void buildPath(int[][] next, int i, int j, List<Integer> path) {
        if (next[i][j] == -1) {
            // Direct edge: just append the destination
            path.add(j);
        } else {
            int k = next[i][j];
            buildPath(next, i, k, path); // fills path up through k
            buildPath(next, k, j, path); // fills path from k to j (k already in list)
        }
    }

    /**************************************************************/
    /* Method: printMatrix */
    /* Purpose: Display an n x n matrix in reference format */
    /* Parameters: */
    /* int[][] matrix - the matrix to print (0-based) */
    /* int n - number of vertices */
    /* String title - label printed above the matrix */
    /* Returns: void (prints to console) */
    /**************************************************************/
    private static void printMatrix(int[][] matrix, int n, String title) {
        System.out.println("\t" + title);
        for (int i = 0; i < n; i++) {
            System.out.print("\t[ ");
            for (int j = 0; j < n; j++) {
                if (j == 0)
                    System.out.printf("%2d", matrix[i][j]);
                else
                    System.out.printf(", %2d", matrix[i][j]);
            }
            System.out.println(" ]");
        }
        System.out.println();
    }
}
