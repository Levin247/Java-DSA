import java.util.Scanner;//Prgm No.2:Take name as input and print a greeting message for that particular name.
public class greetname {
    public static void main(String[] args) {
        Scanner in=new Scanner(System.in);
        System.out.println("Enter a Name:");
        String nm=in.nextLine();
        in.close();
        System.out.println(greet(nm));
        
    }
    static String greet(String nm)
    {
        return nm+" my greetings";
    }
}
