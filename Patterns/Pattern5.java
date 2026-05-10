public class Pattern5 
{   
    public static void main(String[] args) 
    {
        pattern5(5);
    }
static void pattern5(int n)
{
    for(int row=0;row<=2*n;row++)
    {
        int totalColsinRow=(row>n)?2*n-row:row;
        for(int col=0;col<totalColsinRow;col++)//Or we can give col<=totalColsinRows and make it 2*n-row-1.
        {
        System.out.print("* ");
        }
        System.out.println(); 
    }
}
}
