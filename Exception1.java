/*Write a Java program that accepts two integers from the user and performs division.
 Handle the exception if the denominator is zero using ArithmeticException.
Input:
Enter first number: 10  
Enter second number: 0
Output:
Cannot divide by zero.
Explanation:
If the second number is 0, division throws ArithmeticException.
 Use try-catch to handle it and display a user-friendly message.*/
import java.util.*;
public class Exception1
{
	public static void main(String x[])
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter first number:");
		int num1=sc.nextInt();
		System.out.println("Enter second number:");
		int num2=sc.nextInt();
		int div;
		try
		{
			div=num1/num2;
			System.out.println("Div:"+div);
		}
		catch(ArithmeticException ex)
		{
			System.out.println("Exception is:"+ex);
		}
		
	}
}
