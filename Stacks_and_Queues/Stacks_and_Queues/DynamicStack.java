public class DynamicStack extends CustomStack
{
    //Fifth Prgm
    public DynamicStack()
    {
        super();//It will call CustomStack()
    }


    public DynamicStack(int size)
    {
        super();//It will call CustomStack(int size)
    }


    //In Dynamic Stack everything will remain the same except push of CustomStack , so we will want to use the push of DynamicStack and not CustomStack(Parent Class) , so we can override it.

    @Override
    public boolean push(int item)
    {
        //This takes care of it being Full.
        if(this.isFull())
        {
            //double the array size
            int[] temp = new int[data.length * 2];

            //Copy all the previous items in new data
            for(int i = 0; i < data.length; i++)
            {
                temp[i] = data[i];
            }

            
            data = temp;
        }

        //At this point we know that array is not full.
        //Insert Item
        return super.push(item);//Calls the push() method of the Parent Class.
    }

}
