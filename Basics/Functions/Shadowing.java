/*public class Shadowing {
    static int x=90;// Scope of x is between the yellow brackets as it is inside the yellow brackets{} here.
    //It is also a block. static int x  as I'm using x in psvm which is static.If there is not static then
    // I'm using object dependent x (int x) in psvm() which is static. Not possible. Static means object 
    // independent so I add :static int x to use in psvm()  which is static. For now just remember anything 
    // if I wanna use in static like psvm() make it static.
    public static void main(String[] args) {

        System.out.println(x);
        fun();
    }
    static void fun()
    {
        System.out.println(x);
    }
}*/
// What is Shadowing - It is basically a practise of using two variables with the same name within the scope that overlaps.
public class Shadowing {
    static int x=90;     // This will be shadowed at line 23.
    public static void main(String[] args) {
        System.out.println(x);
        int x=40;            // How was he able to intilize x again? // Class variable.
        System.out.println(x); // Think Line 230
        fun();

        //int x; This is declaration 
        // System.out.println(x);
        //x=40;This is initialisation
    }
    static void fun()
    {
        System.out.println(x);
    }
}


// Now x=40 is in scope of purple block and static int x=90 isin scope of yellow block. So now variable with the higher 
// level of scope is hidden.So when we access x again x=90 is hidden and x=40 is printed.
// Output:
/*90
40
90*/






/* Example 1: Shadowing in a Method Block
public class BlockShadowing {
    static int x = 100;

    public static void main(String[] args) {
        System.out.println("Class-level x: " + x); // 100

        int x = 50; // Shadows static x
        System.out.println("Local x in main(): " + x); // 50

        {
            int x = 25; // Shadows main()'s x
            System.out.println("x in inner block: " + x); // 25
        }

        System.out.println("Back to main()'s x: " + x); // 50
    }
}


🔍 Key Insight
Each block can declare its own x, and the innermost one takes precedence. Java allows shadowing as long as the scopes don’t overlap directly.
 */










/*Shadowing happens when a variable declared in a lower (more local) scope has the same name as one in a higher (outer) scope. The inner one temporarily hides or “shadows” the outer one within its block.

🧠 Code Breakdown
public class Shadowing {
    static int x = 90; // Class-level static variable (yellow block)

    public static void main(String[] args) {
        System.out.println(x); // Prints 90 — refers to class-level x

        int x = 40; // Local variable shadows the class-level x
        System.out.println(x); // Prints 40 — refers to local x

        fun(); // Calls method that accesses class-level x
    }

    static void fun() {
        System.out.println(x); // Prints 90 — no local x here, so uses class-level x
    }
}



🎯 Output Explained
90   // From main(): accesses static int x = 90
40   // From main(): accesses local int x = 40
90   // From fun(): accesses static int x = 90 again



📌 Key Concepts You Nailed
- Static context: main() and fun() are static, so they can only directly access static members (static int x).
- Local vs. Class scope: The int x = 40 inside main() is local and shadows the class-level x.
- Scope hierarchy: Inner blocks override outer ones temporarily.

🧪 Bonus Thought
If you remove int x = 40 and just declare int x;, then try to System.out.println(x); before initializing — you'll get a compile-time error: variable x might not have been initialized. Java doesn’t auto-initialize local primitives.
 */












/*Nice catch, Levin — this is where Java’s static vs. non-static rules really matter. Let’s walk through what would happen if fun() wasn’t static.

🧠 Current Setup (Works Fine)
static void fun() {
    System.out.println(x);
}


- main() is static.
- fun() is static.
- So main() can call fun() directly — no object needed.

❌ If You Remove static from fun()
void fun() {
    System.out.println(x);
}


Now fun() becomes non-static, meaning it belongs to an instance of the class, not the class itself.
So this line in main():
fun(); // ❌ Error: Cannot make a static reference to the non-static method


will throw a compile-time error.

✅ Fix: Create an Object
To call a non-static method from a static context, you need an object:
public static void main(String[] args) {
    Shadowing obj = new Shadowing();
    obj.fun(); // ✅ Now it works
}



🔍 Why This Happens
- static means “class-level” — no object needed.
- Non-static methods are “object-level” — they need an instance to access their context (like this, instance variables, etc.).

🧪 Bonus Insight
If x were non-static, then fun() would need to be non-static too to access it directly. Otherwise, you'd need to use obj.x.
Want to explore how this plays out in constructors, static blocks, or even memory layout (stack vs. heap)? You're already thinking like a systems-level coder.
 */