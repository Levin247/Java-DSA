public class LetterCombination
{
    public static void main(String[] args) {
       pad("","12");
    }


    static void pad(String p,String up)
    {
        if(up.isEmpty())
        {
        System.out.println(p);
        return;
        }

        int digit=up.charAt(0)-'0';

        for(int index=(digit-1)*3;index<digit*3;index++)
        {
           char ch=(char)('a'+index);

           pad(p+ch,up.substring(1));

        }
    }
}