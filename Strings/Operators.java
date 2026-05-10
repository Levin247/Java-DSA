import java.util.ArrayList;
public class Operators {
    public static void main(String[] args) {
        System.out.println('a'+'b');
        System.out.println("a"+"b");// It concatenated the Strings.
        System.out.println('a'+3);
        System.out.println((char)('a'+3));

        System.out.println("Levin"+"Thomas");




        /* When we are doing + or whatever with characters it converts it into it's ASCII values 
        using numbers and uses that to solve.*/
        /* With Strings it's not doing that it's actually taking String values.*/



        //Note:
        System.out.println("a"+1);
        /* When an integer is added/concatenated with a String  it is converted to it's Wrapper class integer.*/
        /* integer will be converted to Integer that will call the toString() */
        // System.out.println("a"+1); So this will be the same as: System.out.println("a"+"1");



        System.out.println("Kunal"+ new ArrayList<>()); 
        /* Here toString() of ArrayList class is returning the []'s. ' */

        System.out.println("Kunal"+ new Integer(56));
        

        /* See main point if there is an object in println() the toString method will be called on it.  */





        //Now:
       System.out.println(new Integer(56) + new ArrayList<>());
        /* This line will give me an error.
        Error as the operator + in Java is only defined for primitives and when any one of these values is a String. 
        If we see this: new Integer(56) + new ArrayList<>() is an expression. */

        // See now it will work:
        System.out.println(new Integer(56) + ""+new ArrayList<>());


        /* Basically + operator performs addition on primitives and it is overloaded for String type. */

        /* So the operator + has more fucntionality so this is what we call as operator overloading. */
        /* So on String objects the + operator is being overloaded as it concatenates more than one String */


        /* In Java operator overloading is not supported. In C++ and python it is supported meaning you can change it's fucntionality. */
        /* Operator Overloading gives us poor code and Java made an excpetion for it only in terms if + operator for Strings.  */
        /* But we can't do operator overloading in Java for our own. Only + operator is intenionally overloaded in  Java to support String concatenation. */


        



    }

}
