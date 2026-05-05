/*6.Custom Age Validation
Problem Statement:
Create a program that accepts age from the user.
 If age is less than 18, throw an exception with the message "Not eligible for voting".
Input:
Enter age: 15
Output:
Not eligible for voting
Explanation:
Use throw keyword to manually throw an exception when condition fails.*/
import java.util.*;
public class Exception6
{
	public static void main(String x[])
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter age:");
		int age=sc.nextInt();
		try
		{
			if(age<18)
			{
				throw new Exception("Not eligible for voting");
			}
		}
		catch(Exception ex)
			{
				System.out.println(ex);
			}
	}
}
