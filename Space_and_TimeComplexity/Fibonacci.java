class Fibonacci
{
    public static void main(String[] args) {
        /*for(int i=0;i<11;i++)
        {
            System.out.println(fiboformula(i));
        }*/
       System.out.println(fiboformula(50));
    }

    static int fiboformula(int n)
    {
        //use long instead as it might exceed.
        return (int)((Math.pow(((1+Math.sqrt(5))/2),n)-Math.pow(((1-Math.sqrt(5))/2),n))/Math.sqrt(5));
        //Or put:return (int)(Math.pow(((1+Math.sqrt(5))/2),n)/Math.sqrt(5));
    }

}