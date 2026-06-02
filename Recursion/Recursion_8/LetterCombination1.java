import java.util.ArrayList;

public class LetterCombination1
{
    public static void main(String[] args) {
       System.out.println(pad("","12"));
    }


    static ArrayList<String> pad(String p,String up)
    {
        if(up.isEmpty())
        {
        ArrayList<String> list=new ArrayList<>();
        list.add(p);
        return list;
        }

        int digit=up.charAt(0)-'0';
        //This will conver '2' to 2

        ArrayList<String> lis=new ArrayList<>();

        for(int index=(digit-1)*3;index<digit*3;index++)
        {
           char ch=(char)('a'+index);

           lis.addAll(pad(p+ch,up.substring(1)));

        }

        return lis;
    }
}