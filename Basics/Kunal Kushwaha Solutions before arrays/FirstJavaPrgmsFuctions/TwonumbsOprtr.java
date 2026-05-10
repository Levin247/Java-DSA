import java.util.Scanner; //Prgm No.4:Take in two numbers and an operator (+, -, *, /) and calculate the 
                          //value. (Use if conditions)
public class TwonumbsOprtr {
    public static void main(String[] args) {
        Scanner in=new Scanner(System.in);
        System.out.println("Enter two Numbers and an Operator:");
        int a =in.nextInt();
        int b=in.nextInt();
        char op=in.next().charAt(0);
        in.close();
        System.out.println("Operation:"+Op(a,b,op));
    }
    static int Op(int a,int b,char op)
    {
        if(op=='+')
        return a+b;
        else if(op=='-')
        return a-b;
        else if(op=='*')
        return a*b;
        else if(op=='/')
        {
            if(b==0)
            return 0;
            else
            return a/b;
        }
        else if(op=='%')
        return a%b;
        else
        return 0;
    }
}
