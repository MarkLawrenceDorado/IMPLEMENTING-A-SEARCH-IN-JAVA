//DORADO
package myPackage;

import java.util.*;

public class IMPLEMENTINGAStarSEARCHINJAVA {

    static int[][] grid = {
        {0, 0, 0, 0, 0},
        {0, 0, 1, 0, 0},
        {0, 0, 1, 0, 0},
        {0, 1, 0, 0, 0},
        {0, 0, 0, 0, 0}
    };
    static int ROWS = 5, COLS = 5;

    static List<Node> findPath(Node start, Node goal) {
        PriorityQueue<Node> openSet = new PriorityQueue<>();
        Set<Node> closedSet = new HashSet<>();

        while (!openSet.isEmpty()) {
            Node current = openSet.poll();

            if (current.equals(goal)) {
                List<Node> path = new ArrayList<>();
                while (current != null) {
                    path.add(current);
                    current = current.parent;
                }
                Collections.reverse(path);
                return path;
            }

            closedSet.add(current);
            for (int[] dir : new int[][]{{1, 0}, {-1, 0}, {0, 1}, {0, -1}}) {
                int nx = current.x + dir[0], ny = current.y + dir[1];
                if (nx >= 0 && nx < ROWS && ny < COLS && grid[nx][ny] == 0) {
                    Node neigbor = new Node(nx, ny);
                    if (closedSet.contains(neigbor)) {
                        continue;
                    }

                    double tentativeG = current.gCost + 1;
                    boolean better = false;
                    if (!openSet.contains(neigbor)) {
                        neigbor.hCost = Math.abs(nx - goal.x) + Math.abs(ny - goal.y);
                        better = true;
                    } else if (tentativeG < neigbor.gCost) {
                        better = true;
                    }

                    if (better) {
                        neigbor.gCost = tentativeG;
                        neigbor.parent = current;
                        openSet.add(neigbor);
                    }
                }
            }
        }
        return null;
    }

    public static void main(String[] args) {
        Node start = new Node(0, 0);
        Node goal = new Node(4, 4);
        List<Node> path = findPath(start, goal);

        if (path != null) {
            System.out.println("Path found:");
            for (Node n : path) {
                System.out.println("(" + n.x + ", " + n.y + ")");
            }
        } else {
            System.out.println("No path found");
        }
    }

}
