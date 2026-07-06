public class Maze1 
{
    public static void main(String[] args) 
    {
        Path("",3,3);
    }

    
    static void Path(String p,int r,int c)
    {

        if(r==1 && c==1)
        {
            System.out.println(p);
            return; 
        }


        //Left Recursion Call
        if(r>1)
        {
            Path(p+'D',r-1,c);
        }

        //Right Recursion Call
        if(c>1)
        {
            Path(p+'R',r,c-1);
        }
    }
}
