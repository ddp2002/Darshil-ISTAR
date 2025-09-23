import java.util.Scanner;

class Student1 {
   int rno;
   String name;

   Student1() {
      Scanner var1 = new Scanner(System.in);
      System.out.println("Enter Student Roll No:");
      this.rno = var1.nextInt();
      var1.nextLine();
      System.out.println("Enter Student Name:");
      this.name = var1.nextLine();
      var1.close();
   }

   void getStudent() {
      System.out.println("Student Roll No: " + this.rno);
      System.out.println("Stuednt Name:" + this.name);
   }
}

public class Student 
{
    public static void main(String args[])
    {
        Student1 s1 = new Student1();
        s1.getStudent();
    }    
}
