import java.util.ArrayList;

public class Permutations1
{
    public static void main(String[] args) 
    {
        ArrayList<String> ans=permutationsList("","abc");

        System.out.println(ans);
    }

    static ArrayList<String> permutationsList(String p,String up)
    {
        if(up.isEmpty())
        {
           ArrayList<String> list=new ArrayList<>();
           list.add(p);
           return list; 
        }

        char ch=up.charAt(0);


        ArrayList<String> ans=new ArrayList<>();

        for(int i=0;i<=p.length();i++)
        {
            String first=p.substring(0,i);
            String second=p.substring(i,p.length());

            //list.addAll(list2)
            ans.addAll(permutationsList(first+ch+second, up.substring(1)));
        }
        return ans;
    }
}