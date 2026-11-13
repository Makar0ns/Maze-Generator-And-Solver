import Tools.QueueReferenceBased;

public class BreadthFirstSearch extends Algorithms implements Runnable{

    protected int start_row, start_col, end_row, end_col;

    public BreadthFirstSearch(Cell[][] setMaze, MazeCanvas setCanvas, int n, int m, int s_row, int s_col, int e_row, int e_col){
        super(setMaze,setCanvas,n,m);
        this.start_row = s_row;
        this.start_col = s_col;
        this.end_row = e_row;
        this.end_col = e_col;
    }

    public void run(){
        try{
            //leaving some time before executing BFS
            Thread.sleep(1000);
            bfs(maze[start_row][start_col]);
        } catch(InterruptedException err){
            System.out.println("Thread was interrupted!");
            err.printStackTrace();
        }
    }

    private void bfs(Cell current) throws InterruptedException{
        unvisitMaze();
        QueueReferenceBased queue = new QueueReferenceBased();
        Cell first = current;
        queue.enqueue(current);

        while(!queue.isEmpty()){
            first = (Cell) queue.dequeue();

            //if we find our target, exit the loop
            if(first.row == end_row && first.col == end_col)
                break;

            for( Cell node : getNeighborsBFS(first,false) ){
                if(!node.visited){
                    node.visited = true;
                    queue.enqueue(node);
                }
                canvas.traversalProgress = node;        //giving tracking dot current position of the cell
                canvas.repaint();
                Thread.sleep(100);
            }
        }


        //finding the path back to starting element by backtracking
        first.isOnPath = true;                          //setting target element on path
        while(first.content != maze[0][0].content){
            //looping through neighbors to find parent node
            for( Cell node : getNeighborsBFS(first,true) ){
                if(node.content == first.content - 1){
                    first = node;
                    first.isOnPath = true;
                    canvas.traversalProgress = first;
                    canvas.repaint();
                    Thread.sleep(100);
                }
            }
        }

    }

}
