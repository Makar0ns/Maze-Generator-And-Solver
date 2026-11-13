import java.awt.*;
import javax.swing.JPanel;

public class MazeCanvas extends JPanel{           //JPanel for smooth painting, as it uses buffering

    private Cell[][] maze;
    public Cell traversalProgress;


    public MazeCanvas(Cell[][] newMaze){
        this.maze = newMaze;
    }

    public void drawCell(Graphics g, Cell cell, int start_y, int start_x, int cell_side){

        start_x+=10;
        start_y+=10;

        if(cell.top == Walls.WALL || cell.top == Walls.BORDER) {
            if (cell.top == Walls.BORDER)
                g.setColor(Color.RED);
            else
                g.setColor(Color.BLACK);
            g.drawLine(start_x, start_y, start_x + cell_side, start_y);
        }
        if(cell.left == Walls.WALL || cell.left == Walls.BORDER) {
            if (cell.left == Walls.BORDER)
                g.setColor(Color.RED);
            else
                g.setColor(Color.BLACK);
            g.drawLine(start_x, start_y, start_x, start_y + cell_side);
        }
        if(cell.right == Walls.WALL || cell.right == Walls.BORDER) {
            if (cell.right == Walls.BORDER)
                g.setColor(Color.RED);
            else
                g.setColor(Color.BLACK);
            g.drawLine(start_x + cell_side, start_y, start_x + cell_side, start_y + cell_side);
        }
        if(cell.bottom == Walls.WALL || cell.bottom == Walls.BORDER) {
            if (cell.bottom == Walls.BORDER)
                g.setColor(Color.RED);
            else
                g.setColor(Color.BLACK);
            g.drawLine(start_x, start_y + cell_side, start_x + cell_side, start_y + cell_side);
        }
    }

    public void paintComponent(Graphics g){
        super.paintComponent(g);
        //getting window proportions
         int h = getHeight();
         int w = getWidth();

         //setting cell side size based on window proportion
         int cell_side;
         if( w < h ) cell_side = (w-10)/maze.length;
         else cell_side = (h-10)/maze[0].length;

         //rendering each cell in a maze
         for(int i = 0; i< maze.length; i++){
             for(int j = 0; j<maze[0].length; j++){
                 drawCell(g, maze[i][j], i*cell_side, j*cell_side, cell_side);

                 //if we are backtracking and building a path, draw a square
                 if(maze[i][j].isOnPath){
                     int side = Math.max(5, cell_side/3);
                     int distanceToWall = (cell_side - side)/2 + 10;
                     int start_x = (j * cell_side) + distanceToWall;
                     int start_y = (i * cell_side) + distanceToWall;

                     g.setColor(Color.GREEN);
                     g.fillRect(start_x, start_y, side, side);
                 }
                 else if(maze[i][j].visited){
                     int side = cell_side - 2 ;
                     int start_x = (j * cell_side) + 12;
                     int start_y = (i * cell_side) + 12;

                     g.setColor(new Color(224, 224, 224));
                     g.fillRect(start_x, start_y, side, side);
                 }
             }
         }

         //drawing a dot to show DFS traversal
         if(traversalProgress!=null){
             int diameter = Math.max(5,cell_side/3);
             int distanceToWall = (cell_side - diameter)/2 + 10;
             int circle_x = ( traversalProgress.col * cell_side) + distanceToWall;
             int circle_y = (traversalProgress.row * cell_side) + distanceToWall;
             g.setColor(Color.BLUE);
             g.fillOval(circle_x,circle_y, diameter, diameter);
         }


    }
}
