/*10.Banking Withdrawal Validation
Problem Statement:
Write a Java program that:
Accepts account balance and withdrawal amount
Throws exception if withdrawal amount is greater than balance
Input:
Enter balance: 5000  
Enter withdrawal amount: 7000
Output:
Insufficient balance.
Explanation:
Use manual exception using throw keyword when withdrawal exceeds balance.*/
import java.util.*;
public class Exception10
{
	public static void main(String x[])
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter balance:");
		int balance=sc.nextInt();
		System.out.println("Enter withdrawal amount:");
		int withdrawal_amount=sc.nextInt();
		try
		{
			if(balance<withdrawal_amount)
			{
				throw new Exception("Insufficient balance");
			}
		}
		catch(Exception ex)
			{
				System.out.println(ex);
			}
	}
}

