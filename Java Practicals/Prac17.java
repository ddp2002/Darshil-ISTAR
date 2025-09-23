import java.util.*;
public class Prac17
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        String name;
        int rno,s1,s2,s3,total;
        float per;

        System.out.println("Enter Student Name: ");
        name = sc.nextLine();
        System.out.println("Enter Student Roll No:");
        rno = sc.nextInt();
        sc.nextLine();
        System.out.println("Enter Marks Of Web Programing: ");
        s1 = sc.nextInt();
        System.out.println("Enter Marks Of Python: ");
        s2 = sc.nextInt();
        System.out.println("Enter Marks Of Java: ");
        s3 = sc.nextInt();
        total = s1 + s2 + s3;
        per = total/3;
        if(s1 > 100)
        {
            System.out.println("Please Enter Web Programing Marks Less Than 100");
        }
        else if (s2 > 100)
        {
            System.out.println("Please Enter Python Marks Less Than 100");
        }
        else if( s3 > 100)
        {
            System.out.println("Please Enter Java Marks Less Than 100");
        }
        else
        {
            System.out.println("=======Student Mark Sheet========");
            System.out.println("=================================");
            System.out.println("Student Name : " + name);
            System.out.println("Student Roll No:  : " + rno);
            System.out.println("Marks Of Web Programing: " + s1);
            System.out.println("Marks Of Python: " + s2);
            System.out.println("Marks Of Java: " + s3);
            System.out.println("Total : " + total);
            System.out.println("Pecentage :  " + per + " % ");
            System.out.println("==================================");
        }
        sc.close();
    }
    
}
