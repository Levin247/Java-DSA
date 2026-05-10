public class passingexample {
    public static void main(String[] args) {
        String name="Levin Thomas";
        greet(name);
    }
    static void greet(String nm)
    {
        System.out.println(nm);// It's gonna print Levin Thomas only as I told parameters name of variables
                               // can be different.  
                               // When we call the method greet() Levin Thomas that is passed to greet() and
                            // internally Levin Thomas is passed to nm so that's when name variable is of no 
                            // use.
    }
}
