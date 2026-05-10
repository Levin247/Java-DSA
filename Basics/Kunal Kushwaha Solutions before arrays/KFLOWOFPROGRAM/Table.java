import java.util.Scanner;
public class Table{
    public static void main(String[] args){
        Scanner input =new Scanner(System.in);
        System.out.println("Enter a number:");
        int a=input.nextInt();
        System.out.println("Enter limit:");
        int b=input.nextInt();
        input.close();
        for(int i=1;i<=b;i++)
        System.out.println(a+"*"+i+"="+a*i);
    }
}
