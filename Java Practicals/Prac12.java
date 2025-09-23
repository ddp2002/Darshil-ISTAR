import java.util.*;
public class Prac12
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a Base:");
        int base=sc.nextInt();
        System.out.println("Enter a Height:");
        int height = sc.nextInt();

        int area= base * height / 2;

        System.out.println("Area Of Triangle is " + area);
     sc.close();   
    }
}