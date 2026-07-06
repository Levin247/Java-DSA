public class StackMain 
{
    public static void main(String[] args) throws StackExceptions
    {
        DynamicStack stack = new DynamicStack(5);

        //We can do this also:
        //CustomStack stack = new DynamicStack(5);

        stack.push(34);
        stack.push(45);
        stack.push(2);
        stack.push(9);
        stack.push(18);
        stack.push(19);//It will throw an error for CustomStack but now I made it DynamicStack so it won't throw an error.

           
        System.out.println(stack.pop());
        System.out.println(stack.pop());
        System.out.println(stack.pop());
        System.out.println(stack.pop());
        System.out.println(stack.pop());
        //System.out.println(stack.pop());

    }
}
