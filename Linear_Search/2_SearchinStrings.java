import java.util.Arrays;
public class SearchinStrings {
    public static void main(String[] args) {
        String name="Kunal";
        char target='u';
        System.out.println(Search(name,target));
        System.out.println(Search1(name,target));
        System.out.println(Arrays.toString(name.toCharArray()));/* Here we are just converting String name= Kunal
        to a character array and we are printing it. */
    }

    static boolean Search1(String str,char target)
    {
        if(str.length()==0)
        return false;

            for(char ch:str.toCharArray())/* See here we are converting String str to an character array as  for each loop
            works for array and ArrayList and all only.*/
            {
                if(ch==target)
                return true;
            }
        return false;
    }

    static boolean Search(String str,char target)
    {
        if(str.length()==0)
        return false;
//arr.length
//str.length()
/* If we see them both arr.length doesn't have brackets but str.length() has brackets. Now arr.length doesn't have brackets bcuz
length is a variable, and in str.length(),length() is a method in String class. But internally Strings act as arrays so
internally when computer is working str.length() is like arr.length meaning like str.length as str is an array internally.
*/

//Corrected Version of the above statement by ChatGPT:
/*// arr.length vs str.length()
/* arr.length is a public field giving the size of the array.  
   str.length() is a method of the String class that returns the number of characters in the String.  
   Internally, String stores characters in a char array, and str.length() returns value.length,  
   but as a user, we must treat them differently: arr.length (no brackets), str.length() (with brackets). */

            for(int i=0;i<str.length();i++)
            {
               if(target==str.charAt(i))
               return true;
            }
            return false;
    }
}
  
