/*3.Number Format Validation
Problem Statement:
Write a Java program that accepts a number as a String and converts it into an integer.
 Handle invalid number input using NumberFormatException.
Input:
Enter number: 12A5
Output:
Invalid number format.
Explanation:
If the input contains characters, conversion using Integer.
parseInt() throws a NumberFormatException.*/
import java.util.*;
public class Exception3
{
   public static void main(String x[])
   {  
     try{
       String s="1234 ";
	   int val=Integer.parseInt(s);
	   System.out.println(val);
     }
    catch(NumberFormatException ex)
    { System.out.println("Error is "+ex);
     }
   }
}

