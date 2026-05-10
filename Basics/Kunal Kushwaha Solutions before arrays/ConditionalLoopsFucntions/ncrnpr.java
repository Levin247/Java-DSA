/*import java.util.Scanner;
public class ncrnpr {
    public static void main(String[] args) {
        Scanner in=new Scanner(System.in);
        System.out.println("Enter the values of n and r:");
        int n=in.nextInt();
        int r=in.nextInt();
        in.close();
        if(n>=0 && r>=0 && n>=r) // We can check multiple conditions in java.
        System.out.println("nCr: "+NCR(n,r));
        else
        System.out.println("Invalid Entry");
    }
    static double NCR(int n,int r)
    {
       int fact=1;
       for(int i=1;i<=n;i++)
       fact*=i;
              
       int fac=1;
       for(int j=1;j<=r;j++)
       fac*=j;

       int e=n-r;
       int h=1;
       for(int k=1;k<=e;k++)
       h*=k;

       return fact/((fac*h));
    }
}See the problem here is that we calculate factorial here multiple times which is gonna be inefficient code*/



/*There is no factorial for negative numbers for example (-1)!,(-5)! AND ALL ARE UNDEFINED.See the factorila function is defined as 
n*(n-1)*(n-2)*.....*1 and this works only when n>=0.If you try to compute for something like (-1)!, you would keep decreasing and 
multiplying - it never ends ,i.e. an infinite loop gets formed. So therefore:

Inetger Factorials are defined only for positive integers.
Factorial of negative numbers are not allowed.*/


/* Now we will learn to use BigInteger in Java.This will let us calculate huge factorials without overflow.

1.Import the class:
import java.math.BigInteger;

2.Declare a BigInteger:
BigInteger num=BigInteger.ONE;   //starts with 1

3.Multiply BigIntegers
num=num.multiply(BigInteger.valueOf(5)); As num is 1 it multiplies as 1*5;

4.Divide BigIntegers
BigInteger a = BigInteger.valueOf(10);
BigInteger b= BigInteger.valueOf(2);
BigInteger result=a.divide(b);   //10/2=5

6. See basically BigInteger is a datatype.So we use it like int a, char a same way
BigInteger a;. We can also return BigInteger in method like: static BigInteger factorial(int n){}

7.*****Most Important********:
Any Operation we do in BigInteger use :    .multiply()  .divide()  .add()  .subtract()  .raminder() etc.

8.Because * is for primitives. BigInteger is an object, so we use methods like:
.multiply()
.add()
.subtract() etc..

9.✅ Built-in BigInteger constants:
Constant	Description
BigInteger.ZERO       	Represents the value 0
BigInteger.ONE	        Represents the value 1
BigInteger.TWO	        Represents the value 2
BigInteger.TEN	        Represents the value 10

10.❓Other values like THREE, FOUR, etc.?
You can define them yourself if you use them often:

static final BigInteger THREE = BigInteger.valueOf(3);
static final BigInteger FOUR = BigInteger.valueOf(4);
static final BigInteger FIVE = BigInteger.valueOf(5);*/


// Now instead of calculating the factoril manually for these use can create a factorial method and pass the values into that.That is yr 16th prgm.

import java.math.BigInteger;// Intermediate Java Prgms
import java.util.Scanner;   // Prgm No.15: Find Ncr & Npr
public class ncrnpr
{
    public static void main(String[] args)
    {
        Scanner in=new Scanner(System.in);
        System.out.println("Enter the values of n and r:");
        int n=in.nextInt();
        int r=in.nextInt();
        in.close();
        if(n>=0&&r>=0&&n>=r)
        {
            /*BigInteger f=Fact(n);
            BigInteger q=Fact(r);
            BigInteger h=Fact(n-r); See here instaed of doing this wk what Fact() returns BigInteger itself so do directly.*/
            BigInteger ans=Fact(n).divide(Fact(r).multiply(Fact(n-r)));
            System.out.println("nCr: "+ans);
            BigInteger ans1=Fact(n).divide(Fact(n-r));
            System.out.println("nPr: "+ans1);// See here one thing you might think that in n!/(n-r)! why can't r be negative and so if r is negative it will be 
            //  n-(-r) and we will get a +ve number and so then it will be greater than n. It will be in decimals what we get as now as n-r is > n so when devision happens
            // we will get in decimals.
        }
        else
        System.out.println("Invalid Input");
    }
    static BigInteger Fact(int k)// See my aim here is to calculate factorial of any number as then my code will be simple right and I don't need to calculate factorial
                             //of n ,r,n-r and all seperately.
    {
        BigInteger fact=BigInteger.ONE;
        for(int i=1;i<=k;i++)
        fact=fact.multiply(BigInteger.valueOf(i));// We can't use short-hand operator as BigInteger is an object.
        return fact;
    }
}
/******* Very Important ******** -nCr should always be an (+ve) integer,whole number and can never be in decimals.*/
