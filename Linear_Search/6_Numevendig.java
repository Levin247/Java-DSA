public class Numevendig { // Find Numbers containing even number of digits.
    public static void main(String[] args) {
        int[] nums={12,345,2,6,7896};
        System.out.println(findNumbers(nums));

        System.out.println(digits(12345));
        /*System.out.println(digits(-12345)); Thing is that this won't work for negative Numbers. So for negative
        I'm gonna make changes in the digits method. The thing is that it work for negative numbers bcuz 
        negative numbers are less than 0 right so while(num>0) won't stand true.*/
        System.out.println(digits(-897656));// Now it will work as I have added the thing for it.
        System.out.println(digits(0));/* We made a condition for 0 also as while(num>0) and if num is 0 then
        condition won't hold true. */




        System.out.println(digits2(345678));
        System.out.println(digits2(-345678));

    }
    static int findNumbers(int[] nums){
        int count=0;
        /*************************NOTEBOK*********************************** */
        for(int num:nums)
        if(even(num))
        count++;

        return count;
    }
    // Function to check whether a number contains even number of digits or not.
    static boolean even(int num){
       int numberofDigits=digits(num);
       /*if(numberofDigits%2==0)
       return true;

       return false;*/ // Instead we can do this directly also:

       return numberofDigits%2==0;
    }
    //Count number of digits in a Number.
    static int digits(int num){

        if(num<0)
        num*=-1;

        if(num==0)
        return 1;

         int count=0;
        
        while(num>0){
            count++;
            num/=10;
        }
        return count;
    }



    // Now this is another way to find the number of digits:
    static int digits2(int num)
    {
        if(num<0)
        num*=-1;

        return (int)(Math.log10(num))+1;//Ask how this works.
        /*This log10 is gonna give me the no.of digits of a number in decimal. 
         Now if I would want the no.of digits of the same number in binary we would do log2
         for octal: log8
         for hexadecimal: log16
         */
    }
}
