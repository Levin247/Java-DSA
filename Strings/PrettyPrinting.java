public class PrettyPrinting {
    public static void main(String[] args) {
        float a=453.1224f;
        System.out.printf("Formatted Number is: %.2f",a);
        /* Output: 453.12 */

        System.out.println();

        float b=453.1264f;
        System.out.printf("Formatted Number is %.2f",b);
        /* Output: 453.13 
        Here we can see it is also rounding off. */

        System.out.println();


        System.out.println(Math.PI);
        System.out.printf("Pie: %.3f",Math.PI);


        System.out.println();

        System.out.printf("Hello my name is %s and I am %s","Kunal","Cool");
        /* %s is called as a placeholder. */
    }
}
