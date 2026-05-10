import java.util.Scanner;// Now the prblem with the code here is that it is case sensitive.But we need to make it 
                         // case insensitive.So we need to re-edit the code. Problems here are:
                         /*  Explanation of the improvements:
                        ✅ replaceAll("[^a-zA-Z0-9]", "") → removes spaces and punctuation

                        ✅ toLowerCase() → makes comparison case-insensitive

                        ✅ StringBuilder(s).reverse().toString() → reverses the string easily

                        ✅ Single clean comparison: s.equals(reversed)*/

public class PalindromString {
                                //Prgm No.8:To find out whether the given String is Palindrome or not.
    public static void main(String[] args) {
        Scanner in=new Scanner(System.in);
        System.out.println("Enter a String:");
        String s=in.next();
        in.close();
        if(Palin(s))
        System.out.println(s+" is a Palindrome String.");
        else
        System.out.println(s+" is not a Palindrome String.");
    }
    static boolean Palin(String s)
    {
       String s1="",s2="";
       int len=s.length();
       if(len%2!=0)
       {
         for(int i=0;i<len/2;i++)
         {
            char ch1=s.trim().charAt(i);
            s1+=ch1;
         }
         for(int j=len-1;j>len/2;j--)
         {
            char ch2=s.charAt(j);
            s2+=ch2;
         }
        if(s1.equals(s2))
        return true;
        else
        return false;
       }
       else 
       {
        String s3="",s4="";
        for(int k=0;k<len/2;k++)
        {
            char ch3=s.trim().charAt(k);
            s3+=ch3;
        }
        for(int m=len-1;m>=len/2;m--)
        {
            char ch4=s.trim().charAt(m);
            s4+=ch4;
        }
        if(s3.equals(s4))
        return true;
        else
        return false;
       }
    }
}
