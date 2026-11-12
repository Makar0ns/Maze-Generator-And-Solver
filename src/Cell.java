public class Cell {
    public Walls left, right, top,  bottom;
    public boolean visited;
    public int row, col;
    public int content;

    public Cell(int row,int col){
        this.row = row;
        this.col = col;
        this.visited = false;
        this.content = 0;
        this.left = Walls.WALL;
        this.right = Walls.WALL;
        this.top = Walls.WALL;
        this.bottom = Walls.WALL;
    }

}
