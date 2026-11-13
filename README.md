Instructions: 
1. Set desired grid size by changing N and M variables in MainFrame class.
2. Set starting points for BFS using start_row,start_col, end_row,end_col variables in MainFrame class.
3. Run the program.\
0 < N < 100, 0 < M < 100.\
0 < start_row < N-1, 0 < start_col < M-1, 0 < end_row < N-1, 0 < end_col < M-1.


Design decisions:
I have a package called Tools that contains Stack and Queue from labs implemented as reference based objects.\
Then I have main class MazeFrame which initialises the grid, MazeCanvas that generates canvas and does drawing, Cell that defines each element in the grid,
and then I have Algorithms abstract class, which acts as a superclass for both DepthFirstSearch and BreadthFirstSearch.\
DepthFirstSearch class implements Runnable so it runs on a thread. Inside I have a method dfs which I call in run(). Same principle is applied to BreadthFirstSearch.
In main() I initialise MainFrame object, and two threads - BFS and DFS. I start DFS and wait until it is done and then start BFS.

Changes History: \
Added constructor that generates basic maze filled with 0 as values, borders on all sides, unvisited, and with coordinates X and Y.\
Added border walls for maze, so that you can check if you are in bounds.\
Scrapped Maze class, reformatted it into MazeFrame class, added red color for border elements when grid is drawn.\
Added dfs with backtracking method that visits all cells in a grid and builds a maze out of it.\
Added helper functions for dfs.\
Added showDFS method which uses Runnable interface and Threads to introduce delay so that you can see DFS working in real time.\
Changed Canvas to JPanel superclass in MazeCanvas because it uses buffering so that animation is smoother. \
Added a circle that keeps track of current cell during maze traversal.\
Separated DFS and BFS into different classes that extend Algorithms superclass and implement Runnable interface so that those processes can be put on threads.\
Wrote BFS algorithm that goes through the maze until it finds target node and then builds a path from it.
