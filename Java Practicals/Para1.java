class Student
{
    int rno;
    String name;
    Student(int r,String n)
    {
        this.rno=r;
        this.name=n;
    }
    void getStudent()
    {
        System.out.println("Roll No: " + rno);
        System.out.println("Name : " + name);
    }
}

public class Para1 
{
    public static void main(String args[])
    {
        Student s1 = new Student(1,"Darshil");
        s1.getStudent();
    }
}
