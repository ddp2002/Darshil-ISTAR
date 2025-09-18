import java.util.*;
public class Prac3
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Number 1:");
        int n1=sc.nextInt();
        System.out.println("Enter Number 2:");
        int n2=sc.nextInt();
        System.out.println("Enter Number 3:");
        int n3=sc.nextInt();
        
        if(n1>n2 && n1>n3)
        {
            System.out.println(n1 + " Is Greter Nuumber");
        }
        else if(n2>n1 && n2>n3)
        {
            System.out.println(n2 + " Is Greater Number");
        }
        else if(n3>n2 && n3>n1)
        {
            System.out.println(n3 + " Is Greater Number");
        }
        else
        {
            System.out.println("All The Numbers Are Equal");
        }
        sc.close();
    }
}