import java.util.Scanner; // Prgm No.3:A person is eligible to vote if his/her age is greater than or 
                          //equal to 18. Define a method to find out if he/she is eligible to vote.
public class vote {
    public static void main(String[] args) {
    if(Vote())
    System.out.println("Eligible to Vote");
    else
    System.out.println("Not Eligible to Vote");
        
    }
    static boolean Vote()
    {
        Scanner in=new Scanner(System.in);
        System.out.println("Enter the age:");
        int age=in.nextInt();
        in.close();
        if(age>=18)
        return true;
        else 
        return false;

    }
}
