import java.util.Scanner;
class Age{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Your Age:");
        int age=sc.nextInt();
        if(age >= 18)
        {
            System.out.println("Your Eligible For Voting!");
        }
        else
        {
            System.out.println("Your Not Eligible For Voting.");
        }
        sc.close();
    }
}