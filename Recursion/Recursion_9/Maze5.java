public class Maze5 
{
    public static void main(String[] args) 
    {
        boolean[][] board=
        {
            {true,true,true},
            {true,true,true},
            {true,true,true}
        };
        AllPath("", 0, 0,board);
    }
    
    //This prgm will cause a stack overflow.
    //See Maze6 for correct code
    static void AllPath(String p,int r,int c,boolean[][] maze)
    {
        if(r==maze.length-1 && c==maze[0].length-1)
        {
            System.out.println(p);
            return;
        }

        //All 4 Directions

        if(!maze[r][c])
        {
            return;
        }

        if(r < maze.length-1)
        {
            AllPath(p+'D', r+1, c, maze);
        }

        if(c <maze[0].length-1)
        {
            AllPath(p+'R', r, c+1, maze);
        }

        if(r > 0)
        {
            AllPath(p+'U', r-1, c, maze);
        }

        if(c > 0)
        {
            AllPath(p+'L', r, c-1, maze);
        }
    }
}
