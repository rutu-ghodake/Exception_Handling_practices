/*9.Input Mismatch Handling
Problem Statement:
Write a Java program that accepts an integer using Scanner.
 Handle invalid input using InputMismatchException.
Input:
Enter number: ABC
Output:
Invalid input. Please enter integers only.
Explanation:
If a user enters a string instead of an integer, 
Scanner throws an InputMismatchException.*/
import java.util.*;
public class Exception9
{
	public static void main(String x[])
	{
		Scanner sc=new Scanner (System.in);
		System.out.println("Enter number:");
		int num;
		try
		{
			num=sc.nextInt();
			System.out.println("Number is:"+num);
		}
		catch(InputMismatchException ex)
		{
			System.out.println("Invalid input. Please enter integers only"+ex);
		}
	}
}
