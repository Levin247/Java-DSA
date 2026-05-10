import java.util.Scanner;
public class 8_howstrtoChArrworks {
   public static void main(String[] args) {
    Scanner in=new Scanner(System.in);
    System.out.println("Enter a String:");
    String s=in.nextLine();
    char[] arr=s.toCharArray();
    for(char ch:arr)
    System.out.print(ch+" "); /*System.out.print(ch+' '); Why here when I gave like this ' ' instead of " ", it 
    gave me as numbers.*/
    in.close();
   } 
}
