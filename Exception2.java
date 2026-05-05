/*2.Array Element Access
Problem Statement:
Write a Java program to create an integer array of size 5.
 Allow the user to access an element by index.
 Handle ArrayIndexOutOfBoundsException.
Input:
Enter index: 7
Output:
Invalid index. Please enter an index between 0 and 4.
Explanation:
If the index entered is greater than array size,
 Java throws ArrayIndexOutOfBoundsException.*/
import java.util.*;

public class Exception2
{
    public static void main(String x[])
    {
        Scanner sc = new Scanner(System.in);
        int a[] = new int[5];
        System.out.println("Enter 5 array elements:");
        for(int i = 0; i < a.length; i++)
        {
            a[i] = sc.nextInt();
        }
        System.out.println("Enter index:");
        int index = sc.nextInt();
        try
        {
            System.out.println("Element is: " + a[index]);
        }
        catch(ArrayIndexOutOfBoundsException ex)
        {
            System.out.println("Invalid index. Please enter an index between 0 and 4."+ex);
        }
    }
}