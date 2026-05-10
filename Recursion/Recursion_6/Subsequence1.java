public class Subsequence1
{
    public static void main(String[] args) 
    {
        subsequence("","abc");
    }

    //Unprocessed String = Original String
    //Processed String = Answer String
    static void subsequence(String processed,String unprocessed)
    {
        if(unprocessed.isEmpty())
        {
           System.out.println(processed);
           return; 
        }

        //Take the character and make recursive calls(either take it or ignore it).
        char ch=unprocessed.charAt(0);

        // Take it or ignore it calls.
        subsequence(processed+ch, unprocessed.substring(1));
        subsequence(processed, unprocessed.substring(1));
    }
}