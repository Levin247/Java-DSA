public class Permutations2 
{
    public static void main(String[] args) 
    {
        System.out.println(permutationsCount("","abcd"));
    }

    //Counting the number of permutations
    static int permutationsCount(String p,String up)
    {
        if(up.isEmpty())
        {
            return 1;
        }

        int count=0;

        char ch=up.charAt(0);

        for(int i=0;i<=p.length();i++)
        {
            String first=p.substring(0,i);
            String second=p.substring(i,p.length());

            count=count+permutationsCount(first+ch+second, up.substring(1));
        }

        return count;
    }
}
