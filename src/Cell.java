public class Cell {
    public Walls left, right, top,  bottom;
    public boolean visited;
    public int x, y;
    public int content;

    public Cell(int x,int y){
        this.x = x;
        this.y = y;
        this.visited = false;
        this.content = 0;
        this.left = Walls.WALL;
        this.right = Walls.WALL;
        this.top = Walls.WALL;
        this.bottom = Walls.WALL;
    }

}
