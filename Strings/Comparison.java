public class Comparison {
    public static void main(String[] args) {
        String a="Kunal";
        String b="Kunal";

        String c=a;

        //We know that "Kunal" object is in the String pool.

        //   ==   comaparator
        System.out.println(a==b);

        System.out.println(c==a);

        String name1 =new String("Levin");
        String name2 =new String("Levin");

        System.out.println(name1==name2);



        // .equals method
        System.out.println(name1.equals(name2));


        // System.out.println(name1[0]); This cannot be done.
        /*Although internally Strings works as an array we can't access them using 
        name[0] and all. */
        


        System.out.println(name1.charAt(0));


    }
}
