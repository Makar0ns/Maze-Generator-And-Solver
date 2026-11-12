import java.awt.*;
import javax.swing.JPanel;

public class MazeCanvas extends JPanel{           //JPanel for smooth painting, as it uses buffering

    Cell[][] maze;
    public MazeCanvas(Cell[][] newMaze){
        this.maze = newMaze;
    }
    public Cell dfsProgress;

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
             }
         }

         //drawing a dot to show DFS traversal
         if(dfsProgress!=null){
             int diameter = Math.max(5,cell_side/3);
             int distanceToWall = (cell_side - diameter)/2 + 10;
             int circle_x = ( dfsProgress.col * cell_side) + distanceToWall;
             int circle_y = (dfsProgress.row * cell_side) + distanceToWall;
             g.setColor(Color.BLUE);
             g.fillOval(circle_x,circle_y, diameter, diameter);
         }
    }
}
