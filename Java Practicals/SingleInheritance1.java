import java.util.*;
class Student
{
    int rno;
    String name;
    Scanner sc = new Scanner(System.in);
    
    void setStudent()
    {
        
        System.out.println("Enter Student Roll No:");
        rno = sc.nextInt();
        sc.nextLine();
        System.out.println("Enter Student Name: ");
        name = sc.nextLine();
    }

    void getStudent()
    {
        System.out.println("Student Roll No:  " + rno);
        System.out.println("Student Name : " + name);
    }


}

class Marks extends Student
{
    int m1,m2,m3,total;
    void setMarks()
    {   
        System.out.println("Enter Marks 1: ");
        m1 = sc.nextInt();
        System.out.println("Enter Marks 2: ");
        m2 = sc.nextInt();
        System.out.println("Enter Marks 3: ");
        m3 = sc.nextInt();
        total = m1 + m2 + m3;
        sc.close();
    }
    void getMarks()
    {
        System.out.println("Marks 1 : " + m1);
        System.out.println("Marks 2 : " + m2);
        System.out.println("Marks 3 : " + m3);
        System.out.println("Total : " + total);
    }
}
public class SingleInheritance1 
{
    public static void main(String args[])
    {
        Marks m1 = new Marks();
        m1.setStudent();
        m1.setMarks();
        m1.getStudent();
        m1.getMarks();
    }
    
}
