import java.awt.*;
import java.util.ArrayList;

//superclass that has 2 subclasses for both algorithms and introduces shared methods
abstract class Algorithms implements Runnable{
    protected Cell[][] maze;
    protected MazeCanvas canvas;
    protected int[][] mask = {{0,-1,0,1},{-1,0,1,0}}; //mask to check all neighbors
    protected int n;
    protected int m;

    public Algorithms(Cell[][] setMaze, MazeCanvas setCanvas, int n, int m){
        this.maze = setMaze;
        this.canvas = setCanvas;
        this.n = n;
        this.m = m;
    }

    public void run(){};

    //method to get all neighbors available for current element for DFS
    protected ArrayList<Cell> getNeighborsDFS(Cell curr) {
        ArrayList<Cell> result = new ArrayList<Cell>();
        for(int i = 0; i<mask[0].length; i++) {
            int new_row = curr.row + mask[0][i];//new col coordinate for neighboring cell
            int new_col = curr.col + mask[1][i];//new row coordinate for neighboring cell

            if ((new_row >= 0 && new_row < n) && (new_col >= 0 && new_col < m))
                if (!maze[new_row][new_col].visited)  //checking if current neighbor is not visited
                    result.add(maze[new_row][new_col]);
        }
        return result;
    }

    //method to get all neighbors available for current element for BFS
    protected ArrayList<Cell> getNeighborsBFS(Cell curr,boolean backTracking) {
        ArrayList<Cell> result = new ArrayList<Cell>();
        for(int i = 0; i<mask[0].length; i++) {
            //new coordinates for neighboring cell
            int new_row = curr.row + mask[0][i];
            int new_col = curr.col + mask[1][i];

            if ((new_row >= 0 && new_row < n) && (new_col >= 0 && new_col < m))
                //checking if current neighbor is not visited and not separated by a wall, or if we are backtracking to starting point
                if ((!maze[new_row][new_col].visited || backTracking) && checkForWall(i,curr))
                    result.add(maze[new_row][new_col]);
        }
        return result;
    }


    //checking for walls for BFS
    protected boolean checkForWall(int position, Cell curr){
        switch (position) {
            case 0:
                if(curr.left == Walls.NO_WALL) return true;
                break;
            case 1:
                if(curr.top == Walls.NO_WALL) return true;
                break;
            case 2:
                if(curr.right == Walls.NO_WALL) return true;
                break;
            case 3:
                if(curr.bottom == Walls.NO_WALL) return true;
                break;
        }
        return false;
    }

    //this method iterates through neighboring coordinates until they match our target, and it knocks down walls between them
    protected void deleteWalls(Cell current, Cell next){
        int result_num = 5;
        for(int i = 0; i<mask[0].length; i++) {
            int new_row = current.row + mask[0][i];
            int new_col = current.col + mask[1][i];
            if(new_row==next.row && new_col==next.col) {  //if they match, we found our target
                result_num = i;
                break;
            }
        }
        switch(result_num){
            case 0:                         //next is on the left side of current
                next.right = Walls.NO_WALL;
                current.left = Walls.NO_WALL;
                break;
            case 1:                         //next is on the top side of current
                next.bottom = Walls.NO_WALL;
                current.top = Walls.NO_WALL;
                break;
            case 2:                         //next is on the right side of current
                next.left = Walls.NO_WALL;
                current.right = Walls.NO_WALL;
                break;
            case 3:                         //next is on the bottom side of current
                next.top = Walls.NO_WALL;
                current.bottom = Walls.NO_WALL;
                break;
            default:
                System.out.println("Delete was called on non-existing next neighbor!");
                break;
        }

    }

    //setting visited to false for BFS
    protected void unvisitMaze(){
        for(int i = 0; i < n; i++)
            for(int j = 0; j < m; j++)
                maze[i][j].visited = false;
    }
}
