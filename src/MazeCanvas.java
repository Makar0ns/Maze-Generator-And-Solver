import java.awt.*;

public class MazeCanvas extends Canvas{

    Cell[][] maze;
    public MazeCanvas(Cell[][] newMaze){
        this.maze = newMaze;
    }


    public void drawCell(Graphics g, Cell cell, int start_y, int start_x, int cell_side){
        start_y += 5;
        start_x += 5;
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

    public void paint(Graphics g){
        //getting window proportions
         int h = getHeight();
         int w = getWidth();

         //setting cell side size based on window proportion
         int cell_side;
         if( w < h ) cell_side = w/maze.length;
         else cell_side = h/maze[0].length;

         //rendering each cell in a maze
         for(int i = 0; i< maze.length; i++){
             for(int j = 0; j<maze[0].length; j++){
                 drawCell(g, maze[i][j], i*cell_side, j*cell_side, cell_side);
             }
         }
    }
}
