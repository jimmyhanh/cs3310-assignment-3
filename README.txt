========================================================
CS 3310 - Programming Assignment 3
Optimal Path Cost using Dynamic Programming
Hung Anh Ho  |  Login ID: 018189015
Spring 2026
========================================================

------------------
FILES
------------------
  Prog3.java   - Main program (DP algorithm, menu, output)
  Input.java   - Input validation utility class
  README.txt   - This file
  ANALYSIS.txt - Algorithm analysis and runtime discussion

  requirements/
    inputA     - Sample input file A (6 vertices)
    inputB     - Sample input file B (6 vertices)
    inputC     - Sample input file C (6 vertices)

------------------
HOW TO COMPILE
------------------
Open a terminal in the project directory and run:

  javac Input.java Prog3.java

Both files must be compiled together because Prog3 depends on Input.

------------------
HOW TO RUN
------------------
After compiling, run:

  java Prog3

The program displays a menu:

  1. Test a file  - prompts for a file name (e.g., requirements/inputA),
                    then prompts for a start vertex and an end vertex
                    (both 0-indexed, start must be less than end).
                    Prints the initialized cost matrix, applies the DP
                    recurrence, prints the optimal cost matrix, and
                    reports the minimum cost and the optimal path.
  2. Exit         - terminates the program.

------------------
INPUT FILE FORMAT
------------------
Line 1 : n  (number of vertices, integer)
Lines 2+: upper-triangular edge weights, one row per source vertex i,
          listing cost(i, i+1)  cost(i, i+2) ... cost(i, n-1)

Vertices are 0-indexed (0 through n-1).
Only forward edges (i -> j where i < j) are stored.

Example (6 vertices, 0..5):
  6
  10 50  5 12 27
     23 16 38 44
        30 15 33
           33 43
              12

------------------
SAMPLE RUN
------------------
  java Prog3

  Enter your option: 1
  Enter a file name (inputA): requirements/inputA

  Initialized Matrix:
  [  0, 10, 50,  5, 12, 27 ]
  [ -1,  0, 23, 16, 38, 44 ]
  [ -1, -1,  0, 30, 15, 33 ]
  [ -1, -1, -1,  0, 33, 43 ]
  [ -1, -1, -1, -1,  0, 12 ]
  [ -1, -1, -1, -1, -1,  0 ]

  Enter start vertex (0..5): 0
  Enter end   vertex (0..5): 5

  Optimal Cost Matrix:
  [  0, 10, 33,  5, 12, 24 ]
  [ -1,  0, 23, 16, 38, 44 ]
  [ -1, -1,  0, 30, 15, 27 ]
  [ -1, -1, -1,  0, 33, 43 ]
  [ -1, -1, -1, -1,  0, 12 ]
  [ -1, -1, -1, -1, -1,  0 ]

  Min Cost: 24
  Path: 0 => 4 => 5
