import java.util.Scanner; //Flow Of Program
                          //Prgm No.3:Take a number as input and print the multiplication table for it.
public class MultiTable {
    public static void main(String[] args) {
        Scanner in=new Scanner(System.in);
        System.out.println("Enter a Number:");
        int num=in.nextInt();
        in.close();
        mulTable(num);
    }
    static void mulTable(int num)
    {
       for(int i=1;i<=10;i++)
       System.out.println(num+"*"+i+" = "+num*i);
    }
}
