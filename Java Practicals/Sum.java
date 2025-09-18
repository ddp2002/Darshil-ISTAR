import java.util.*;
class Sum
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        int n;
        System.out.println("Enter The Value Of N:");
        n = sc.nextInt();
        if(n<=0)
        {
            System.out.println("Please Enter A Positive Number!");
        }
        else
        {
            int sum=0;
            for(int i=1;i<=n;i++)
            {
                sum=sum+i;
            }
            System.out.println("Sum Of 1 to " + n + " Numbers Is: " + sum);
            sc.close();
        }  
    }
}