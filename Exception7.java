/*7.Nested Try-Catch Program
Problem Statement:
Write a Java program with nested try-catch blocks:
Outer try: division
Inner try: array access
Handle both exceptions properly.
Input:
Enter array index: 6
Output:
Invalid array index.
Explanation:
Demonstrates nested exception handling structure.*/
import java.util.*;
public class Exception7
{
	public static void main(String x[])
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter array size:");
		int a[]=new int[5];
		System.out.println("Enter array element:");
		for(int i=0;i<a.length;i++)
		{
			a[i]=sc.nextInt();
		}
		System.out.println("Enter index:");
		int index=sc.nextInt();
		try
		{
			int num = 10;

			try
			{
				System.out.println("Element is: " + a[index]);
			}
			catch(ArrayIndexOutOfBoundsException ex)
			{
				System.out.println("Invalid array index.");
			}

			int result = num / a[0];
			System.out.println("Division result: " + result);
		}
		catch(ArithmeticException ex)
		{
			System.out.println("Cannot divide by zero.");
		}
	}
}
