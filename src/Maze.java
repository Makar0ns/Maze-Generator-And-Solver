public class Maze {
    Cell[][] maze;

    public Maze(int n, int m){
        maze = new Cell[n][m];
        for(int i = 0; i< n; i++){
            for(int j = 0; j<m; j++){
                maze[i][j] = new Cell(i,j);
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
}
