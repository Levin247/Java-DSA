import java.util.Stack;
//First Prgm: Stacks

//Stack is a class.
public class InBuiltExamples
{
    public static void main(String[] args) 
    {
        //This means stack can hold only Integer objects.
        Stack<Integer> stack = new Stack<>();

        stack.push(34);
        stack.push(45);
        stack.push(2);
        stack.push(9);
        stack.push(18);

        //One convention is that whenever we remove any item from a data structure, you return the item that is being removed or you display it.
        //So stack.pop() returns an integer, but if the Stack was of String it would return a String.
        System.out.println(stack.pop());
        System.out.println(stack.pop());
        System.out.println(stack.pop());
        System.out.println(stack.pop());
        System.out.println(stack.pop());
        System.out.println(stack.isEmpty());
        //NOTEBOOK

        //Now if nothing is present in the Stack and then we remove that is if we call pop() then it will give an Exception.
        System.out.println(stack.pop());


        //When do we use the data structures like stacks and queues, like when we want the answers so far in questions like we wanna put the results to use them later on , or we want a particular group of elements inside a data structure for a period of time.
    }
}