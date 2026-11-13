import java.awt.*;
import java.util.ArrayList;
import java.util.Collections;
import Tools.StackReferenceBased;

public class DepthFirstSearch extends Algorithms implements Runnable {

    public DepthFirstSearch(Cell[][] setMaze, MazeCanvas setCanvas, int n, int m){
        super(setMaze,setCanvas,n,m);
    }


    public void run(){
        try{
            //leaving some time before executing DFS
            Thread.sleep(1000);
            dfs(maze[0][0]);
        } catch(InterruptedException err){
            System.out.println("Thread was interrupted!");
            err.printStackTrace();
        }
    }

    private void dfs(Cell current) throws InterruptedException{
        current.visited = true;
        current.content = 1;
        StackReferenceBased stack = new StackReferenceBased();
        stack.push(current);

        while(!stack.isEmpty()) {
            ArrayList<Cell> neighbors;
            neighbors = getNeighborsDFS(current);

            if(!neighbors.isEmpty()) {              //if cell has unvisited neighbors
                Collections.shuffle(neighbors);     //shuffling the arraylist
                Cell next = neighbors.getFirst();   //getting first random unvisited neighbor

                next.content = current.content + 1;
                deleteWalls(current,next);
                current = next;
                current.visited = true;
                stack.push(current);
            }
            else {
                stack.pop();
                if(!stack.isEmpty())
                    current = (Cell)stack.peek();
            }

            canvas.traversalProgress = current;        //giving tracking dot current position of the cell
            canvas.repaint();
            Thread.sleep(100);              //waiting 100 ms before moving on
        }
    }

}
