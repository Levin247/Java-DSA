import java.util.ArrayList;

public class ASCIIvalue2
{
   public static void main(String[] args) 
   {
    System.out.println(subsequenceASCII1("", "ab"));
   } 




    //Returning it as a String
    static ArrayList<String> subsequenceASCII1(String p,String up)
    {
        if(up.isEmpty())
        {
           ArrayList<String> list=new ArrayList<>();
           list.add(p);
           return list;
        }

        
        //Take the character and make recursive calls(either take it or ignore it).
        char ch=up.charAt(0);

        ArrayList<String> first=subsequenceASCII1(p+ch, up.substring(1));
        ArrayList<String> second=subsequenceASCII1(p, up.substring(1));
        //This ch+0 will you u the ASCII value of a character.
        ArrayList<String> third=subsequenceASCII1(p+(ch+0), up.substring(1));

        
        first.addAll(second);
        first.addAll(third);

        return first;//Even right we can return after if we do right.allAll(left);
    }
}