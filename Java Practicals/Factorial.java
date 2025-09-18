import java.util.*;
class Factorial
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        int n;
        System.out.println("Enter The The Nuumber:");
        n = sc.nextInt();
        if(n<=0)
        {
            System.out.println("Please Enter A Positive Number!");
        }
        else
        {
            long fact=1;
            for(int i=1;i<=n;i++)
            {
                fact=fact*i;
            }
            System.out.println("Factiorial Of " + n + " Is: " + fact);
            sc.close();
        }  
    }
}
