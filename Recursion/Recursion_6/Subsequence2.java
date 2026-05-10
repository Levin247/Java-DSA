import java.util.ArrayList;

public class Subsequence2
{
    public static void main(String[] args) 
    {
        System.out.println(subsequence("","abc"));
    }


     //Adding all the subsets to an arraylist and here we are not adding an ArrayList as parameter as it's easy.
    static ArrayList<String> subsequence(String processed,String unprocessed)
    {
        if(unprocessed.isEmpty())
        {
           ArrayList<String> list=new ArrayList<>();
           list.add(processed);
           return list;
        }

        //Take the character and make recursive calls(either take it or ignore it).
        char ch=unprocessed.charAt(0);

        //Here: left = Take character,  right = ignore character
        ArrayList<String> left=subsequence(processed+ch, unprocessed.substring(1));
        ArrayList<String> right=subsequence(processed, unprocessed.substring(1));


        left.addAll(right);
        

        return left;//Even right we can return after if we do right.allAll(left)
    }

}
