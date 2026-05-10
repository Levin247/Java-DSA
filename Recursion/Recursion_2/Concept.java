public class Concept 
{
    public static void main(String[] args) 
    {
        fun(5);
    }

    static void fun(int n)
    {
        if(n==0)
        {
            return;
        }

        System.out.println(n);
        //fun(n--);//See this will give an infinite loop.
        //Detailed Explanantion in notebook.
        fun(--n);//This works normally.
        //n-- vs --n: See Notebook
    }
}
