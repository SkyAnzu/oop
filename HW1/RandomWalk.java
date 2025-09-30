/**
 * Simulates a random walk in a 2D grid until it reaches the boundary.
 * Download algs4.jar
 * File\project Structure\Modules\Dependencies\ + \ Select algs4.jar
 * compile: javac -cp ".;..\..\..\algs4.jar" RandomWalk.java
 * run: java -cp ".;..\..\..\algs4.jar" RandomWalk <n>
 */

import edu.princeton.cs.algs4.*;

public class RandomWalk {
    public static void main(String[] args) {
        int n = Integer.parseInt(args[0]);
        StdDraw.setScale(-n - 0.5, n + 0.5);
        StdDraw.clear(StdDraw.GRAY);
        StdDraw.enableDoubleBuffering();

        int x = 0, y = 0;
        int steps = 0;
        while (Math.abs(x) < n && Math.abs(y) < n) {
            StdDraw.setPenColor(StdDraw.WHITE);
            StdDraw.filledSquare(x, y, 0.45);
            double r = Math.random();
            if      (r < 0.25) x--;
            else if (r < 0.50) x++;
            else if (r < 0.75) y--;
            else if (r < 1.00) y++;
            steps++;
            StdDraw.setPenColor(StdDraw.BLUE);
            StdDraw.filledSquare(x, y, 0.45);
            StdDraw.show();
            StdDraw.pause(40);
        }
        StdOut.println("Total steps = " + steps);
    }
}
