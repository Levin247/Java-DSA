public class Skipping1 
{
    public static void main(String[] args) 
    {
        skip("","baccdah");
    }

    static void skip(String p,String up)
    {
        if(up.isEmpty())
        {
            System.out.println(p);
            return;
        }

        char ch=up.charAt(0);
        //Everytime we do up.substring(1) a new string is created.
        if(ch=='a')
        {
            skip(p,up.substring(1));
        }
        else
        {
            skip(p+ch,up.substring(1));
        }
    }
}
