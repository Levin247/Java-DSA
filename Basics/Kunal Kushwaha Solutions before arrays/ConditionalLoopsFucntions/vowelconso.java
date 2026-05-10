import java.util.Scanner;// Intermediate Prgms
                        //Prgm No.21:Java Program Vowel Or Consonant

public class vowelconso {
    public static void main(String[] args) {
        Scanner in=new Scanner(System.in);
        System.out.println("Enter a character:");
        //char ch=in.next().trim().charAt(0); See don't do this a then if we enter ae, ae will come as a Vowel or Consonant.
        // So we should check if the string is only of one character.
        String s=in.nextLine();// If we use only in.next() the spaces will be removed so if we wanna enter literal space and then 
                               // press enter it won't come as invalid if we use in.next();  .
        char ch=s.charAt(0);
        in.close();
        if(!Character.isLetter(ch)||s.length()!=1)// This is how you check if Chracter is not a letter.
        {
            System.out.println("Invalid Input");
            System.exit(0);
        }
        if(isVow(ch))
        System.out.println("Vowel");
        else
        System.out.println("Consonant");
    }



    // This code is wrong but we can return the switch itself. See now as enhanced switch is an expression that's why we are able to return
    // here but for classical switch this does not happen as classical switch isn't an expression.


   /* static boolean VowCons(char ch)
    {
        // ch=Character.toLowerCase(ch); Actually I don't need to write this line also,we can directly put in switch
        switch(Character.toLowerCase(ch))
        {
            case 'a','e','i','o','u' ->true; // The thing here is that we do not need a return statement here.
            default ->false;
        }
    }
}*/

static boolean isVow(char ch)
{
    return switch(Character.toLowerCase(ch))// See return is here so it doesn't matter.
    {
        case 'a','e','i','o','u' ->true;
        default ->false;
    };// This ; is put here as switch here acts as an expression and it needs termination so.
}
}















/*to Convert characters to uppercase or lowercase:
char ch='A';
char lower=Character.toLowerCase(ch);
S.O.Pln(lower);

// To covert Strings to lowercase:
String s="Hello";
String lower=s.toLowerCase();

See now to check if a Character is a letter or not then use:
Character.isLetter(char ch)*/

/* Enhanced Switch Syntax:
switch (variable)
{
   case value1 -> statement1;
   case value2 -> statement2;
   default -> Statement;
}

Example of Return Value from Switch:
String res=switch(grade){
   case "A" ->"Excellent";
   case "B" ->"Good";
   case "C" ->"Fair"
   default ->"Invalid Grade";
};
S.O.Pln(result);


Multi-Label Case:

char ch='A';
switch(Character.toLowerCase(ch))
{
   case 'a','e','i','o','u' ->S.O.Pln("Vowel");
   default -> S.O.Pln("Consonant or Non-Letter");
}

So basicaally -> replaces : and break.

**********Very Important*********** Here the switch itslef is considered as an expression so it can be assigned or returned.
boolean isVowel=switch(ch){
 case'a','e','i','o','u' -> true;  // the thing here is that you don't need to type return keyword here. See the thing is that enhanced switch 
                                   is an expression and not a statement block so so return won't work for rnhsnced switch but does work for classical
                                   switch.
 default ->false;
};


So yes — the -> does not make it an expression, it enables switch to become one, by defining each case as yielding a value.

⚠️ Key Rule:
If you use ->, then:

Every case must yield a value.

The whole switch block must evaluate to something if it's being used as an expression.






See th thing here is that you can use switch as to be assigned to a varibale and also can be returned. Switch being assigned to a variable is shown 
in the above example but it being returned as a whole is shown below:

return switch(grade)
{
case"A"->"Excellent";
case "B" ->"Good";
default ->"Invalid";
};
So here the whole switch expression returns a value. */