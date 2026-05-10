import java.util.Scanner;//Check
public class Calc
{
    public static void main(String[] args) {
        Scanner in =new Scanner(System.in);
        int ans=0;
        //Take input from user untill user does not press X or x so here we do not know the number of
        // iterations so we use while() loop.
        while(true)//  In C we used to give while(1) but here we can't do that and give while(true) itself.
        //Take operator as input
        {
            System.out.println("Enter the operator:");
            char op=in.next().trim().charAt(0);// trim() not necessarily required but for nextLine() pakka
                                                     // it is required:explanation in notebook.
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

/* See in terminal window after you give an operator and 2 numbers and get the result is still runs meaning it asks
 you to enter an operator again as it an infinte while loop*/