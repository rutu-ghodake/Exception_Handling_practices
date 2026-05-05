/*4.Multiple Catch Blocks Program
Problem Statement:
Write a Java program that:
Takes two integers
Stores them in an array
Divides first element by second
 Handle:
ArithmeticException
ArrayIndexOutOfBoundsException
Input:
Enter first number: 10  
Enter second number: 0
Output:
Error: Cannot divide by zero.
Explanation:
Use multiple catch blocks to handle different exceptions separately.*/
import java.util.*;

public class Exception4
{
    public static void main(String x[])
    {
        Scanner sc = new Scanner(System.in);

        int a[] = new int[2];

        System.out.println("Enter first number:");
        a[0] = sc.nextInt();

        System.out.println("Enter second number:");
        a[1] = sc.nextInt();

        try
        {
            int result = a[0] / a[1];
            System.out.println("Result is: " + result);
        }
        catch(ArithmeticException ex)
        {
            System.out.println("Error: Cannot divide by zero."+ex);
        }
        catch(ArrayIndexOutOfBoundsException ex)
        {
            System.out.println("Error: Array index is out of bounds."+ex);
        }
    }
}