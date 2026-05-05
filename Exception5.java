/*5.Null String Length Finder
Problem Statement:
Write a Java program that assigns null to a String variable and tries to find its length.
 Handle NullPointerException.
Input:
(No input required)
Output:
String is null. Cannot calculate length.
Explanation:
Calling .length() on null throws NullPointerException.*/
import java.util.*;
public class Exception5
{
	public static void main(String x[])
	{
		Scanner sc=new Scanner(System.in);
		String s=null;
		try
		{
			int len = s.length();
			System.out.println("Length is: " + len);
		}
		catch(NullPointerException ex)
		{
			System.out.println("Error:"+ex);
		}
	}
}
