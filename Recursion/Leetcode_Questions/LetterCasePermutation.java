import java.util.ArrayList;
import java.util.List;

public class LetterCasePermutation
{
    public static void main(String[] args) 
    {
        String str = "a1b2";

        System.out.println(letterCasePermutation(str));
    }

    static List<String> letterCasePermutation(String s)
    {
        //Processed and Unprocessed
        return permute("", s);
    }

    static List<String> permute(String p, String up)
    {
        // Base Case
        if(up.isEmpty())
        {
            List<String> list = new ArrayList<>();
            list.add(p);
            return list;
        }

        char ch = up.charAt(0);

        // If digit, only one recursive call
        if(Character.isDigit(ch))
        {
            return permute(p + ch, up.substring(1));
        }

        // Lowercase branch
        List<String> lower = permute(p + Character.toLowerCase(ch),up.substring(1));

        // Uppercase branch
        List<String> upper = permute(p + Character.toUpperCase(ch),up.substring(1));

        lower.addAll(upper);

        return lower;
    }
}