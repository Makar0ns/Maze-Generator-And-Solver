import javax.swing.*;
import java.math.*;
import java.util.*;



public class MazeFrame extends JFrame{
    int n = 4;
    int m = 4;
    Cell[][] maze = new Cell[n][m];
    int[][] mask = {{0,-1,0,1},{-1,0,1,0}}; //mask to check all neighbors

    public MazeFrame(){
        setTitle("My Maze");
        setSize(700, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        initiateMaze();
        //displayMaze();
        dfs(maze[0][0]);
        displayMaze();
        add(new MazeCanvas(maze));
    }

    public void initiateMaze(){
        maze = new Cell[n][m];
        for(int i = 0; i< n; i++){
            for(int j = 0; j<m; j++){

                //initiating cells
                maze[i][j] = new Cell(i,j);

                //setting top and bottom borders
                if(i==0) maze[i][j].top = Walls.BORDER;
                else if(i==n-1) maze[i][j].bottom = Walls.BORDER;

                //setting left and right borders
                if(j==0) maze[i][j].left = Walls.BORDER;
                else if(j==m-1) maze[i][j].right = Walls.BORDER;
            }
        }
    }

    public void dfs(Cell current){
        current.visited = true;
        current.content = 1;
        Stack<Cell> stack = new Stack<>();
        stack.push(current);

        while(!stack.empty()) {
            ArrayList<Cell> neighbors;
            neighbors = getNeighbors(current);
            if(!neighbors.isEmpty()) {//if cell has unvisited neighbors
                //System.out.println();
                Cell next = neighbors.getFirst(); //getting first random unvisited neighbor
                deleteWalls(current,next);
                current = next;
                current.visited = true;
                current.content++;
                stack.push(current);
            }
            else {
                stack.pop();
                if(!stack.isEmpty())
                    current = stack.lastElement();
            }

        }
    }

    //method to get all neighbors available for current element
    public ArrayList<Cell> getNeighbors(Cell curr) {
        ArrayList<Cell> result = new ArrayList<Cell>();
        for(int i = 0; i<mask[0].length; i++){
            int new_x = curr.x+mask[0][i];//new x coordinate for neighboring cell
            int new_y = curr.y+mask[1][i];//new y coordinate for neighboring cell

            if((new_x>=0 && new_y>=0) && (new_x<=n-1 && new_y<=m-1))
                if (!maze[new_x][new_y].visited)  //checking if current neighbor is not visited -> add it to the list
                    result.add(maze[new_x][new_y]);
        }
        Collections.shuffle(result); //shuffling the arraylist
        return result;
    }

    //this method iterates through neighboring coordinates until they match our target, and it knocks down walls between them
    public void deleteWalls(Cell current, Cell next){
        int result_num = 5;
        for(int i = 0; i<mask[0].length; i++) {
            int new_x = current.x + mask[0][i];
            int new_y = current.y + mask[1][i];
            if(new_x==next.x && new_y==next.y) {  //if they match, we found our target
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


    public void displayMaze(){
        for(int i = 0; i < maze.length; i++) {
            for (int j = 0; j < maze[0].length; j++) {
                System.out.print(maze[i][j].content + " ");
            }
            System.out.println();
        }
    }



    public static void main(String[] args){
        new MazeFrame().setVisible(true);
    }
}
