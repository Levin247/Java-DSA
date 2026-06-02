import java.util.ArrayList;

public class Maze3 
{
    public static void main(String[] args) 
    {
        System.out.println(Path("",3,3));
    }


    static ArrayList<String> Path(String p,int r,int c)
    {
        if(r==1 && c==1)
        {
            ArrayList<String> list=new ArrayList<>();
            list.add(p);
            return list;
        }

        ArrayList<String> list=new ArrayList<>();

        if(r>1 && c>1)
        {
            // D-> Diagonal
            list.addAll(Path(p+'D',r-1,c-1));
        }
        if(r > 1)
        {
            // V -> Vertical
            list.addAll(Path(p+'V',r-1,c));
        }

        if(c > 1)
        {
            // H-> Horizontal
            list.addAll(Path(p+'H',r,c-1));    
        }

        return list;
    }
}
