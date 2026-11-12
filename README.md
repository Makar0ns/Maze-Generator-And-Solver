Added constructor that generates basic maze filled with 0 as values, borders on all sides, unvisited, and with coordinates X and Y.
Added border walls for maze, so that you can check if you are in bounds.
Scrapped Maze class, reformatted it into MazeFrame class, added red color for border elements when grid is drawn.
Added dfs with backtracking method that visits all cells in a grid and builds a maze out of it.
Added helper functions for dfs.
Added showDFS method which uses Runnable interface and Threads to introduce delay so that you can see DFS working in real time.
Changed Canvas to JPanel superclass in MazeCanvas because it uses buffering so that animation is smoother. 
Added a circle that keeps track of current cell during maze traversal.