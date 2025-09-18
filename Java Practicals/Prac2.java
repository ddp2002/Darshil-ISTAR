import java.util.*;
public class Prac2
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter A Number:");
        int n=sc.nextInt();
        if(n%2==0)
        {
            System.out.println(n + " Is Even Number");
        }
        else
        {
            System.out.println(n + " Is Odd Number");
        }
        sc.close();
    }
}