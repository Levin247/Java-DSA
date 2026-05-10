public class funoverloading {
    public static void main(String[] args) {
        fun(78);// Calls int return_type fun()
        fun("Kunal")// Calls String return_type fun()
        int ans=sum(3,4)
        int anns1=sumk(3,4,5);
        System.out.println(ans);
        System.out.println(anns1);
    }
    static void fun(int a )
    {
System.out.println(a);
    }
    static void fun(String name)
    {
        System.out.println(name);
    }
    // If two or more fucntions have the same name with the same or diff return_type is called function overloading
    //They can exist if the parameters are different.

    static int fun1(int a)// This fun1() code gives error as type of argument is same in number and type.
    {

    }
    static int fun1(int b)
    {
        
    }

// Function overloading happens at compile time.So for overloading to happen either the no of arguments must be different,
//or the type of arguments must be different.
/*Function (or method) overloading in Java does happen at compile time, and it requires that:
- The number of arguments is different, or
- The types of arguments are different, or
- The order of arguments is different (when types are different)
So your statement is mostly correct, but to be fully accurate, we should include the third condition:
Overloading can also occur when the order of parameters is different, provided their types differ.


🔍 Example to Illustrate All Three
class Demo {
    void show(int a) { System.out.println("int"); }              // 1 arg
    void show(int a, int b) { System.out.println("2 ints"); }    // different count
    void show(double a, double b) { System.out.println("2 doubles"); } // different types
    void show(String s, int x) { System.out.println("String, int"); }  // different order
    void show(int x, String s) { System.out.println("int, String"); }  // different order
}


All these are valid overloads. But this is not valid:
void show(int a) { ... }
int show(int a) { ... } // ❌ Not allowed — return type alone doesn't distinguish overloads



🧠 Why This Matters for You
Since you're mastering DSA and prepping for FAANGM interviews, understanding compile-time polymorphism is key to:
- Designing clean, modular APIs
- Avoiding ambiguity in method resolution
- Writing testable, readable code with overloads for different input types
Want to explore how Java resolves overloads when there's ambiguity between primitive widening, autoboxing, and varargs? That’s a juicy edge case worth dissecting.

Yes Levin, that is function overloading 💡—but with a twist worth noting.
✅ Why It’s Overloading
Function overloading in Java means:
- Same method name (show)
- Different parameter types, order, or number
In your case:
void show(int x, String name) { }
void show(String name, int x) { }


These differ by parameter order, which Java treats as a valid overload.
⚠️ But Be Careful…
While this compiles fine, it can be risky in practice:
- If you call show(10, "Levin"), it clearly matches the first:  void show(int x, String name) { }
- But show("Levin", 10) matches the second:  void show(String name, int x) { }
- If you accidentally swap arguments, the compiler won’t complain—it’ll just call the other method.
This kind of overload is legal but fragile, especially in large codebases or APIs. Defensive programmers often avoid overloads that differ only by parameter order to reduce ambiguity.
Want to try a quick experiment to see how Java resolves these calls? I can sketch a test class with outputs.

 */
static int sum(int a, int b)
{
    return a+b;
}
static int sum(int a, int b,int c)
{
    return a+b+c;
}
}

