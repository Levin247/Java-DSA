public class Maze
{
    public static void main(String[] args) 
    {
        System.out.println(Count(3,3));
    }


    static int Count(int r,int c)
    {
        //We do this as then there is only one path left after reaching last row or last column to the target.
        if(r==1||c==1)
        {
            return 1;
        }

        // Call for the Downward(Down) Direction
        int down=Count(r-1, c);

        // Call for the Right Direction
        int right=Count(r,c-1);

        return down+right;
    }
}
