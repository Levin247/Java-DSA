import java.util.Arrays;
public class Output {
    public static void main(String[] args) {
        System.out.println(56);
        /*Actually this 56 is a String itself. Meaning it's getting printed as a String.
        Open the println and see and from there open valueOf() and see. */

        /* So whatever we put in println() in the end it will print them as a String only. */

        
        System.out.println("Levin");



        System.out.println(new int[]{2,3,4,5,});
        System.out.println(Arrays.toString(new int[]{2,3,4,5,}));
        /* Now this is very important, as in the first line I'm just printing arrays but in the
        second line I'm printing Arrays.toString.  So we know that every thing in println() is 
        converted to Strings but see first line there some random thing is getting printed as 
        internally it is saying it to do so but in the second line we did Arrays.toString() so 
        it's calling toString() method from Arrays class which has a different defined method 
        that makes it appear as an array. */

        /* In the first line also toString is there in the form of obj.toString().*/
        /* So basically it's overriding the toString method, similarily we can also make our own toString() method.*/



        String name=null;
        System.out.println(name);
        /* See how null is getting works internally. 
        See null cannot be converted to a String via toString.See in valueOf() method.*/



        System.out.println(89);
        Integer num=new Integer(89);
        System.out.println(num.toString());

    }
}
