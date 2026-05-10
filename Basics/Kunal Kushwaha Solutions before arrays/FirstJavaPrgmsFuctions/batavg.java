import java.util.Scanner;//Intermediate Prgms
                         //Prgm No.9:Calculate Batting Averagev(Incomplete)
public class batavg{
    public static void main(String[] args) {
        Scanner in=new Scanner(System.in);
        System.out.println("Enter the Total Runs scored:");
        int runs=in.nextInt();
        System.out.println("Enter the Number of times gotten out:");
        int out=in.nextInt();
        in.close();
        System.out.println("Batting Average: "+Avg(runs,out));
    }
    static float Avg(int runs,int out)
    {
        Scanner in=new Scanner(System.in);
        System.out.println("Enter the the player has played any Match:");
        int m=in.nextInt();
        in.close();
        if(runs==0)
        {
            if(out==0)
            if(m>0)
            return Float.POSITIVE_INFINITY;
            else
            return 0;
            else 
            return 0;
        }
        return (float)runs/out;
    }
}
