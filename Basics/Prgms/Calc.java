import java.util.Scanner;//Check
public class Calc
{
    public static void main(String[] args) {
        Scanner in =new Scanner(System.in);
        int ans=0;
        //Take input from usewr untill user does not press X or x
        while(true)
        //Take operator as input
        {
            System.out.println("Enter the operator:");
            char op=in.next().trim().charAt(0);
            System.out.println();
            if(op=='+'||op=='-'||op=='*'||op=='/'||op=='%'){
                //input 2 numbers
                System.out.println("Enter 2 numbers:");
                int num1=in.nextInt();
                int num2=in.nextInt();
                in.close();
                System.out.println();
                if(op=='+')
                ans=num1+num2;
                if(op=='-')
                ans=num1-num2;
                if(op=='*')
                ans=num1*num2;
                if(op=='/')
                {
                    if(num2!=0)
                    ans=num1/num2;
                }  
                if(op=='%')
                ans=num1%num2;         

    }
    else if(op=='x'|| op=='X')
    break;
    else
    System.out.println("Invalid Operation");
    System.out.println(ans);
}

    }
}

/* See in terminal window after you give an operator and 2 numbers and get the result is still runs meaning it ask
s you to enter an operator again as it an infinte while loop*/