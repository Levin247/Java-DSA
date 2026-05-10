import java.util.Scanner;
public class restring {
    public static void main(String[] args) {
       /*  String message=greet();
        System.out.println(message);*/
        Scanner in=new Scanner(System.in);
        System.out.println("Enter your name");       
        String nm=in.next();
        String personmess=myGreet(nm); // The parameter used here and in the actual method can be same or diff.
        System.out.println(personmess);
        
    }
    static String greet()                  // If I specified String as return_type String should 
                                           // only be returned and not some other data type.                                      
                                            // Eg- I do return 23.5 here it willshow error
    {
        String greeting="How are you";
        return greeting;
    }

    /*return_type name(arguments) //when I dont wanna use Scanner again and again but pass the value when 
                                 // I call the method in main(), for that I use parameters
    /*Great question, Levin — this is about method parameters vs. user input in Java, and it’s a smart shift toward cleaner, modular code.
🧠 What the Statement Means
Instead of repeatedly using Scanner to take input inside every method, you pass values as arguments when calling the method from main(). This makes your code:
- More modular
- Easier to test
- Free from unnecessary I/O clutter
🔁 Scanner Approach (Less Modular)
void show() {
    Scanner sc = new Scanner(System.in);
    int x = sc.nextInt();
    String name = sc.next();
    // use x and name
}


Here, every time show() runs, it asks the user for input. Not ideal for reuse or testing.
✅ Parameter-Based Approach (Better Design)
void show(int x, String name) {
    // use x and name directly
}


Then in main():
public static void main(String[] args) {
    Demo d = new Demo();
    d.show(10, "Levin"); // values passed directly
}


🔍 Why This Matters for You
- You can unit test methods with different inputs easily.
- You avoid mixing logic with input handling, which is key for interview-ready code.
- It aligns with your goal of writing robust, production-quality code.
Want to refactor a Scanner-heavy snippet together and modularize it using parameters? I can help you sketch that out.
 */

    /*  {
     body
     return statement
    }   */
       


    static String myGreet(String name)          // This parameter can be String nm also.
    {
        String mess="Hello"+name;
        return mess;
    }
}
    



