public class Maze6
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


        //I am considering this block in my path
        maze[r][c]=false;


        //Down
        if(r < maze.length-1)
        {
            AllPath(p+'D', r+1, c, maze);
        }

        //Right
        if(c <maze[0].length-1)
        {
            AllPath(p+'R', r, c+1, maze);
        }

        //Up
        if(r > 0)
        {
            AllPath(p+'U', r-1, c, maze);
        }

        //Left
        if(c > 0)
        {
            AllPath(p+'L', r, c-1, maze);
        }

        //This line is where the function will be over.
        /*
        So before the function gets removed also remove the changes that were made by that function.
        */

        maze[r][c]=true;

        
    }
}
