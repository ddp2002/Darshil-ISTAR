import java.util.*;
public class Prac14
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Your Name : ");
        String name = sc.nextLine();

        System.out.println("Enter Your Roll No:");
        int rno = sc.nextInt();
        
        sc.nextLine();
        
        System.out.println("Enter Deparment : ");
        String dept = sc.nextLine();
        
        System.out.println("Enter Course: ");
        String co = sc.nextLine();
        
    
        System.out.println("Enter Contact No: ");
        long con = sc.nextLong();
        
        sc.close();

        System.out.println("====Personal Data=====");
        System.out.println("Name : " + name);
        System.out.println("Roll No: " + rno);
        System.out.println("Department : " + dept);
        System.out.println("Course : " + co);
        System.out.println("Contact No: " + con);
        System.out.println("======================");

    }
}