import java.util.*;
public class Prac13
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a Radius Of Circle:");
        double rds = sc.nextDouble();
        double PI = 3.14;
        double  area = PI * rds * rds ;
        System.out.println("Area Of Circle is " + area);
        sc.close();
    }
}