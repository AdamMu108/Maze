/*
package org.example;

import java.util.*;

public class MazeSafetyPathFinder {




    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter maze width: ");
        int width = scanner.nextInt();
        System.out.print("Enter maze height: ");
        int height = scanner.nextInt();

        Tile[][] maze = MazeGenerator.generateMaze(width, height);

        Perceptron perceptron = getPerceptron();

        Random rand = new Random();
        int[] startPos = MazeGenerator.getRandomValidPosition(maze, rand);
        int[] endPos;
        do {
            endPos = MazeGenerator.getRandomValidPosition(maze, rand);
        } while (startPos[0] == endPos[0] && startPos[1] == endPos[1]);

        int startX = startPos[0], startY = startPos[1];
        int endX = endPos[0], endY = endPos[1];

        List<String> testedPath = new ArrayList<>();
        List<Node> path = AStar.findPath(maze, startX, startY, endX, endY, perceptron, testedPath);

        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                final int cx = x, cy = y;
                char c;
                if (cx == startX && cy == startY) c = 'S';
                else if (cx == endX && cy == endY) c = 'E';
                else if (path != null && path.stream().anyMatch(n -> n.x == cx && n.y == cy)) c = '*';
                else if (maze[cx][cy].type == Tile.Type.OBSTACLE) c = 'X';
                else if (maze[cx][cy].type == Tile.Type.GRASS) c = '.';
                else c = '~';
                System.out.print(c + " ");
            }
            System.out.println();
        }

        if (path != null && !path.isEmpty()) {
            System.out.println("Path found!");
            System.out.println("Number of steps (*) from start to end: " + path.size());
        } else {
            System.out.println("No safe path found.");
        }

        System.out.println("Tested path:");
        for (String step : testedPath) {
            System.out.print(step + " ");
        }
        System.out.println();

        System.out.println("_________________\nSymbol Meanings:");
        System.out.println(" S → Start");
        System.out.println(" E → End");
        System.out.println(" * → Path");
        System.out.println(" X → Obstacle");
        System.out.println(" . → Grass");
        System.out.println(" ~ → Water");



    }

    private static Perceptron getPerceptron() {
        double[][] trainingData = {
                {0, 1, 10}, {1, 9, 8}, {0, 1, 4}, {0, 9, 0}, {0, 3, 2}, {1, 7, 9}, {0, 6, 7}, {0, 8, 10},
                {0, 7, 5}, {1, 4, 7}, {0, 1, 8}, {0, 4, 3}, {0, 7, 0}, {0, 9, 0}, {1, 8, 9}, {0, 8, 3},
                {1, 0, 6}, {1, 8, 1}, {1, 6, 2}, {0, 8, 0}, {1, 7, 4}, {0, 0, 0}, {1, 7, 7}, {1, 7, 0},
                {1, 10, 10}, {1, 2, 0}, {1, 0, 1}, {1, 7, 1}, {1, 2, 5}, {1, 2, 6}, {0, 0, 4}, {0, 10, 0},
                {1, 4, 0}, {1, 9, 2}, {1, 6, 1}, {0, 9, 4}, {1, 8, 9}, {0, 6, 5}, {0, 8, 6}, {0, 7, 3},
                {0, 1, 6}, {0, 0, 10}, {1, 6, 7}, {1, 6, 10}, {1, 7, 0}, {1, 4, 5}, {1, 2, 7}, {0, 7, 4},
                {1, 5, 3}, {1, 10, 1}, {0, 2, 5}, {1, 0, 5}, {0, 2, 10}, {1, 4, 0}, {0, 2, 8}, {1, 0, 10},
                {1, 4, 5}, {0, 9, 2}, {0, 6, 3}, {0, 6, 10}, {0, 10, 3}, {0, 8, 2}, {0, 9, 9}, {0, 9, 2},
                {0, 2, 2}, {1, 6, 3}, {1, 0, 6}, {0, 3, 3}, {1, 3, 8}, {1, 4, 0}, {1, 6, 7}, {1, 6, 6},
                {0, 10, 1}, {1, 3, 7}, {0, 6, 0}, {1, 10, 10}, {1, 2, 8}, {1, 5, 8}, {0, 1, 1}, {1, 9, 6},
                {0, 8, 9}, {1, 4, 2}, {0, 5, 6}, {1, 3, 9}, {0, 10, 8}, {0, 9, 3}, {1, 6, 0}, {0, 8, 1},
                {1, 6, 0}, {1, 0, 4}, {1, 0, 4}, {1, 8, 10}, {1, 10, 6}, {1, 8, 8}, {1, 3, 8}, {1, 8, 2},
                {1, 2, 2}, {1, 6, 2}, {1, 5, 3}, {0, 7, 7}

        };
        int[] labels = {
                1, 0, 1, 1, 1, 0, 1, 1, 1, 0, 1, 1, 1, 1, 0, 1, 0, 0, 0, 1, 0, 0, 0, 0, 0, 0, 0, 0,
                0, 0, 1, 1, 0, 0, 0, 1, 0, 1, 1, 1, 1, 1, 0, 0, 0, 0, 0, 1, 0, 0, 1, 0, 1, 0, 1, 0,
                0, 1, 1, 1, 1, 1, 1, 1, 0, 0, 0, 1, 0, 0, 0, 0, 1, 0, 1, 0, 0, 0, 0, 0, 1, 0, 1, 0,
                1, 1, 0, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1

        };

        Perceptron perceptron = new Perceptron(3);
        perceptron.train(trainingData, labels, 100);
        return perceptron;
    }
}
*/
