import java.util.Scanner;//Counts the number of times the digit 7 appears in a given number.
class Repnum
{
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        System.out.println("Enter a number:");
        int num=sc.nextInt();
        sc.close();
        int c=0;
        while(num>0)
        {
            int rem=num%10;
            if(rem==7)
            c++;
            num=num/10;
        }
        System.out.println(c);
    }
}