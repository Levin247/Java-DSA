import java.util.Scanner;

class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter your name: ");
        String name = sc.nextLine();
        System.out.println("Name: " + name);
        System.out.println("Hello");

        System.out.print("Enter something: ");
        String mm = sc.next();
        System.out.println(mm);

        sc.nextLine(); // Clear the buffer before reading a float

        System.out.print("Enter a floating point number: ");
        float k = sc.nextFloat();
        System.out.println("Float value=" + k);
        sc.close();
         
    }
}