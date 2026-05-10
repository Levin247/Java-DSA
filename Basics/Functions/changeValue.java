import java.util.Arrays;// ADD this as without this if we use Arrays.toString() means error will pop up.
public class changeValue {
    public static void main(String[] args) {
        //create an array
        int[] arr={1,3,4,2,45,6};
        change(arr);
        System.out.println(Arrays.toString(arr));// Arrays.toString() changes the arrays values to String values.
    }
    static void change(int[] num)
    {
        num[0]=99;// If you make a change to the object via reference variable then there will be change
                  // in the original also.
    }
}
// Question is whether this method is gonna change the original array. 
//In NOTEBOOK:
 // In java there is only CALL BY VALUE  and it does not support call by reference.
 //Arrays are mutable so if we change the value of the array in the method then the change will be visible in the og array also.
// So the answer is YES, the method will change the original array.