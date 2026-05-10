public class ASCIIvalue1
{
   public static void main(String[] args) 
   {
    subsequenceASCII("", "ab");
   } 


   static void subsequenceASCII(String p,String up)
    {
        if(up.isEmpty())
        {
           System.out.println(p);
           return; 
        }

        //Take the character and make recursive calls(either take it or ignore it).
        char ch=up.charAt(0);

        subsequenceASCII(p+ch, up.substring(1));
        subsequenceASCII(p, up.substring(1));
        /*Whenever one side is a String, Java automatically converts the other side into a String and performs concatenation.*/
        subsequenceASCII(p+(ch+0),up.substring(1));
    }
}
