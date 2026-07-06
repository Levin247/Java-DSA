public class CustomStack
{
    //Connecting Prgms: StackMain and StackExceptions
    //Fourth Prgm

    //The data array is implemented as a Stack.
    //data is a reference variable that is inside the CustomStack object (in heap memory), not inside the stack
    protected int[] data;
    //Whenever this array will be full we will create an array of twice the size and then copy the array elements to the new one.
    //So this is DynamicStack, see DynamicStack.java Prgm


    //Size is not a field in the CustomStack object bcuz it is static and static variables belong to the class and not the object.
    private static final int DEFAULT_SIZE = 10;

    int ptr = -1; 

    public CustomStack()
    {
        //When nothing is passed I want it to use the DEFAULT_SIZE.

        this(DEFAULT_SIZE);

    }

    public CustomStack(int size)
    {
        //See NOTEBOOK
        this.data = new int[size];
    }


    public boolean push(int item)
    {
        //If the array is full and if we try to access an element that is outside it might give ArrayOutofBounds Exception.
        if(isFull())
        {
            System.out.println("Stack is Full");
            return false;
        }
        ptr++;
        data[ptr] = item;
        return true;
    }

    public int pop() throws StackExceptions
    {
        if(isEmpty())
        {
            throw new StackExceptions("Cannot pop from an Empty Stack!");
        }

        //int removed = data[ptr];
        //ptr--;
        //return removed;
        return data[ptr--];
    }

    public int peek() throws StackExceptions
    {
        if(isEmpty())
        {
            throw new StackExceptions("Cannot peek from an Empty Stack!");
        }
        return data[ptr];
    }

    public boolean isFull()
    {
        return ptr == data.length-1; //ptr is at last index.
    }

    public boolean isEmpty()
    {
        return ptr == -1;
    }

}
/*


See stack is defined by only by from index (0 to ptr).

### How `pop()` Works in an Array-Based Stack

A stack implemented using an array **does not physically remove an element** when `pop()` is called. Instead, it changes the **logical boundary** of the stack.

Consider:

```java
return data[ptr--];
```

Execution happens in this order:

1. Read `data[ptr]` (the top element).
2. Return that value.
3. Decrement `ptr`.

Example before `pop()`:

```
Index:   0    1    2    3    4
       +----+----+----+----+----+
Value: |34  |45  | 2  | 9  |18  |
       +----+----+----+----+----+
                             ^
                           ptr = 4
```

After `pop()`:

```
Index:   0    1    2    3    4
       +----+----+----+----+----+
Value: |34  |45  | 2  | 9  |18  |
       +----+----+----+----+----+
                        ^
                      ptr = 3
```

Notice that **18 is still present in the array**, but it is no longer part of the stack because `ptr` now points to index `3`.

The logical stack becomes:

```
Top
 ↓
9
2
45
34
```

### Important Concepts

* Returning an array element (`return data[i]`) **does not remove it**.
* Arrays never remove elements automatically.
* The stack is considered to contain only the elements from **index `0` to `ptr`**.
* Anything beyond `ptr` is ignored, even if the values are still stored in memory.

### If you want to physically clear the array entry

You could write:

```java
int removed = data[ptr];
data[ptr] = 0;
ptr--;
return removed;
```

Here:

* `int removed = data[ptr];` → Reads the value.
* `data[ptr] = 0;` → Overwrites the array element with `0`.
* `ptr--;` → Moves the logical top of the stack.
* `return removed;` → Returns the original top element.

This also works, but clearing the array entry is **not necessary** for a correct stack implementation. Simply decrementing `ptr` is sufficient because the stack is defined by the range `0` to `ptr`.

 */