import java.util.Arrays;
public class Methods {
    public static void main(String[] args) {
        
        String name="Kunal Kushwaha";
        System.out.println(Arrays.toString(name.toCharArray()));

        System.out.println(name.toLowerCase());
        //Even though I made my name to LowerCase the original object won't get changed as Strings are immutable.
        // So new object is created when I do name.toLowerCase()
        //If I wanna re-assign name I can do name=name.toLowerCase() but see here the og object Kunal Kushwaha is not changing, the name is just pointing to the new object created by name.toLowerCase().
        System.out.println(name);

        System.out.println(name.indexOf('a'));
        System.out.println("          Levin     ".strip());
        System.out.println(Arrays.toString(name.split(" ")));


        String str="My name is Levin Thomas";
        System.out.println(Arrays.toString(str.split(" ")));
    }

}
