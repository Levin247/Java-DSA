import java.util.Arrays;
public class Maze7
{
    public static void main(String[] args) 
    {
        boolean[][] board=
        {
            {true,true,true},
            {true,true,true},
            {true,true,true}
        };
        int[][] path=new int[board.length][board[0].length];
        AllPathPrint("", 0, 0,board,path,1);
    }
    

    static void AllPathPrint(String p,int r,int c,boolean[][] maze,int[][] path,int step)
    {
        if(r==maze.length-1 && c==maze[0].length-1)
        {

            path[r][c]=step;
            //As last step is also a step the above was added.
            for(int[] arr:path)
            {
                System.out.println(Arrays.toString(arr));
            }
            System.out.println(p);
            System.out.println();

            return;
        }

        //All 4 Directions

        if(!maze[r][c])
        {
            return;
        }


        //I am considering this block in my path
        maze[r][c]=false;
        path[r][c]=step;


        if(r < maze.length-1)
        {
            AllPathPrint(p+'D', r+1, c, maze,path,step+1);
        }

        if(c <maze[0].length-1)
        {
            AllPathPrint(p+'R', r, c+1, maze,path,step+1);
        }

        if(r > 0)
        {
            AllPathPrint(p+'U', r-1, c, maze,path,step+1);
        }

        if(c > 0)
        {
            AllPathPrint(p+'L', r, c-1, maze,path,step+1);
        }

        //This line is where the function will be over.
        /*
        So before the function gets removed also remove the chnages that were made by that function.
        */

        maze[r][c]=true;
        path[r][c]=0;
    }
}
