import javax.swing.*;

public class MazeFrame extends JFrame{
    int n = 10;
    int m = 10;
    Cell[][] maze = new Cell[n][m];

    public MazeFrame(){
        setTitle("My Maze");
        setSize(700, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        initiateMaze();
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
