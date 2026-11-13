import javax.swing.*;
import java.math.*;
import java.util.*;



public class MazeFrame extends JFrame{
    //setting dimensions for the maze
    private final int n = 20;
    private final int m = 20;

    //setting start and end point for BFS
    private final int start_row = 0;
    private final int start_col = 0;
    private final int end_row = n-1;
    private final int end_col = m-1;

    private Cell[][] maze = new Cell[n][m];
    private MazeCanvas canvas;

    public MazeFrame(){
        setTitle("My Maze");
        setSize(700, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        initiateMaze();
        canvas = new MazeCanvas(maze);
        canvas.traversalProgress = maze[0][0];
        add(canvas);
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


    public static void main(String[] args){
        MazeFrame frame = new MazeFrame();
        Algorithms DFS = new DepthFirstSearch(frame.maze, frame.canvas, frame.n, frame.m);
        Thread showDFSThread = new Thread(DFS);
        Algorithms BFS = new BreathFirstSearch(frame.maze, frame.canvas, frame.n, frame.m, frame.start_row, frame.start_col, frame.end_row, frame.end_col);
        Thread showBFSThread = new Thread(BFS);

        frame.setVisible(true);
        //starting DFS thread
        showDFSThread.start();
        try {
            showDFSThread.join();
        }catch(InterruptedException e){

        }
        //starting BFS thread
        showBFSThread.start();
        try {
            showBFSThread.join();
        }catch(InterruptedException e){

        }
    }
}
