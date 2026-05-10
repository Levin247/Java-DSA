import java.util.Scanner;
public class swap {
   public static void main(String[] args) {
    int a =10;
    int b=20;
    // Swap numbers logic
    /*int temp=a;
    a=b;
    b=temp;
    System.out.println(a+" "+b);*/
    Swap(a,b);// It did not swap why-In notebook.
    String name="Levin Thomas";
    changeName(name);
    System.out.println(name);
   // System.out.println(naam);
   // System.out.println(nnn);Can't as error as nnn is outside scope of changeName() so error.
  // Not possible as naam is in the scope of the changeName() method only so if we try to print it shows error. 
   //We can't access variables defined in a fuction outside the fuction.This is called scoping.
   } 
   static void changeName(String naam)  // This method does not change the name to Albin Alex he will teach.
   {
    naam="Albin Alex";
    int nnn=99;
   }



   //Trying swap using fucntions 
   static void Swap(int a,int b)
   {
    int temp=a;
    a=b;
    b=temp;
   }
}
