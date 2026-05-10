public class Palindrome {
 public static void main(String[] args) {
    String str=null;
    System.out.println(isPalindrome(str));
 }   

 static boolean isPalindrome(String str)
 {


    if(str==null || str.length()==0)/*null is not of size 0 so I put that as a check first or else I'll get and error
    if I put str.length() as first bcuz as str is null and null doesn't have a length so when doing str.length() it will 
    give error. */
    {
        return true;
    }

    str=str.toLowerCase();

    for(int i=0;i<=str.length()/2;i++)
    {
        char start=str.charAt(i);
        char end=str.charAt(str.length()-1-i);

        if(start!=end)
        {
            return false;
        }
    }
    return true;
 }

}
