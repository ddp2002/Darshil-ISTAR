import java.util.Scanner;
class Employee1 {
   int eno;
   String name;
   double basic;
   double hra;
   double ta;
   double da;
   double it;
   int pf;
   double total;

   Employee1() 
   {
      Scanner var1 = new Scanner(System.in);
      System.out.println("Enter Employee No:");
      this.eno = var1.nextInt();
      var1.nextLine();
      System.out.println("Enter Employee Name:");
      this.name = var1.nextLine();
      System.out.println("Enter Basic Salary:");
      this.basic = var1.nextDouble();
      var1.close();
   }

   void calculate() {
      this.hra = this.basic * 10.0 / 100.0;
      this.ta = this.basic * 2.0 / 100.0;
      this.da = this.basic * 55.0 / 100.0;
      this.it = this.basic * 5.0 / 100.0;
      this.pf = 1800;
      this.total = this.basic + this.hra + this.ta + this.da - (double)this.pf - this.it;
   }

   void getEmployee() {
      System.out.println("---------Employee Data----------");
      System.out.println("--------------------------------");
      System.out.println("Employee Name: " + this.name);
      System.out.println("Employee No.: " + this.eno);
      System.out.println("Employee Basic Salary: " + this.basic);
      System.out.println("House Rent Allownce: " + this.hra);
      System.out.println("Travel Allownce: " + this.ta);
      System.out.println("Dearness Allownce: " + this.da);
      System.out.println("Provident Fund: " + this.pf);
      System.out.println("Employee Total Salary: " + this.total);
      System.out.println("--------------------------------");
   }
}

public class Employee
{
    public static void main(String args[])
    {
        Employee1  e1 = new Employee1();
        e1.calculate();
        e1.getEmployee();

    }
}
