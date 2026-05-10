import java.util.Scanner;
public class just {
    public static void main(String[] args) {
      Scanner in=new Scanner(System.in);
      System.out.println("Enter a String:");  
      String s=in.nextLine();
      char ch=s.charAt(1);
      System.out.println(s);
      System.out.println(ch);
      in.close();
    }
}
