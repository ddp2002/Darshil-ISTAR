import java.util.*;
class Student
{
    int rno;
    String name;
    Student()
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Student Roll No:");
        rno = sc.nextInt();
        sc.nextLine();
        System.out.println("Enter Student Name:");
        name = sc.nextLine();
        sc.close();

    }
    void getStudent()
    {
        System.out.println("Student Roll No: " + rno);
        System.out.println("Stuednt Name:" + name);
    }
}
public class Con2
{
    public static void main(String args[])
    {
        Student s1 = new Student();
        s1.getStudent();
    }
}