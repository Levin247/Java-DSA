public class xyz {
    public static void main(String[] args) {
        {
            String s="race a car";
            s=s.toLowerCase();
            String n="";
            for(int i=0;i<s.length();i++)
            {
                char ch=s.charAt(i);
                if(Character.isLetterOrDigit(ch))
                n+=ch;
            }
            System.out.println(n);
        }
    }
}
