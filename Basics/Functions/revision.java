public class revision {
    public static void main(String[] args) {
        //int a=10;
        //int m=a/0;
        double t=34.22;
        double x=t/0.0;
        System.out.println(x); // We get output as Infinity.
        //System.out.println(m); If we print this we get ArithmeticException: / by zero.
        // If we divide by zero in integer then we get ArithmeticException but if we divide by 
        // zero in double then we get Infinity.
        // If we divide by zero in float then we get NaN.
        //If we devide by zero in Long then we get ArithmeticException.
        // If we devide by zero in short then we get ArithmeticException.
        // If we devide by zero in byte then we get ArithmeticException.
        float y=34.22f;
        float z=y/0.0f;
        System.out.println(z); // We get output as NaN/Infinity.
    }
}
