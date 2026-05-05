/*8.Finally Block Demonstration
Problem Statement:
Write a Java program that performs division and includes a finally block that always executes.
Input:
Enter numbers: 10 0
Output:
Cannot divide by zero.
Program execution completed.
Explanation:
The finally block executes whether an exception occurs or not.*/
import java.util.*;

public class Exception8
{
	public static void main(String x[])
	{
		Scanner sc = new Scanner(System.in);

		System.out.println("Enter first number:");
		int num1 = sc.nextInt();

		System.out.println("Enter second number:");
		int num2 = sc.nextInt();

		try
		{
			int div = num1 / num2;
			System.out.println("Division: " + div);
		}
		catch(ArithmeticException ex)
		{
			System.out.println("Cannot divide by zero.");
		}
		finally
		{
			System.out.println("Program execution completed.");
		}
	}
}