import java.util.Scanner;
public class greetname {
    public static void main(String[] args)
    {
        Scanner input=new Scanner(System.in);
        System.out.println("Enter your name:");
        String nm=input.nextLine();
        input.close();
        System.out.println("Greetings to you "+nm+"!");
    }
    
}
