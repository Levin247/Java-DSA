import java.util.Scanner;//// Intermediate Java Prgms
                         //Prgm No.16: Reverse A String In Java
public class strreverse 
{
    public static void main(String[] args) {
        Scanner in=new Scanner(System.in);
        System.out.println("Enter a string:");
        String s =in.nextLine();
        in.close();
        System.out.println("Reversed String:"+Rev(s));
    }
    static String Rev(String s)
    {
        String str="";
        for(int i=s.length()-1;i>=0;i--)
        {
            char ch=s.charAt(i);
            str+=ch;
        }
        return str;
    }
}
/* See here for example if we enter an input like ab\ncd what happens is:       */
