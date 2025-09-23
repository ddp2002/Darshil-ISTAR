import java.util.*;

public class Prac10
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
        
        int greatest = (n1 > n2)?(n1 > n3 ? n1 : n3) : (n2 > n3 ? n2 : n3);
        System.out.println("Greatest Number Amoung 3 Three Number:" + greatest);

        sc.close();
    }
    
}