public class LetterCombination2
{
    public static void main(String[] args) {
       System.out.println(padCount("","12"));
    }


    static int padCount(String p,String up)
    {
        if(up.isEmpty())
        {
        return 1;
        }
        int count=0;
        int digit=up.charAt(0)-'0';

        for(int index=(digit-1)*3;index<digit*3;index++)
        {
           char ch=(char)('a'+index);

           count=count+padCount(p+ch,up.substring(1));

        }
        return count;
    }
}