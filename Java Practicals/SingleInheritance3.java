import java.util.*;
class Employee
{
    Scanner sc = new Scanner(System.in);
    int eno;
    String ename,city;

    void setEmployee()
    {
        System.out.println("Enter Employee No: ");
        eno = sc.nextInt();
        sc.nextLine();
        System.out.println("Enter Employee Name: ");
        ename = sc.nextLine();
        System.out.println("Enter Employee City: ");
        city = sc.nextLine();
    }
    void getEmployee()
    {
        System.out.println("Employee No: " + eno);
        System.out.println("Employee Name: " + ename);
        System.out.println("Employee City: " + city);
    }
}
class Salary extends Employee
{
    int basic,hra,ta,it,total;
    void setSalaray()
    {   
        super.setEmployee();
        System.out.println("Enter Basic Salary: ");
        basic = sc.nextInt();
        System.out.println("Enter HRA: ");
        hra = sc.nextInt();
        System.out.println("Enter TA: ");
        ta = sc.nextInt();
        System.out.println("Enter IT: ");
        it = sc.nextInt();
        total = basic + hra + ta -it;
    }
    void getSalary()
    {  
        super.getEmployee();
        System.out.println("Basic Salay: " + basic);
        System.out.println("HRA: " + hra);
        System.out.println("TA: " + ta);
        System.out.println("IT: " + it);
        System.out.println("Total: " + total);
    }
 }
public class SingleInheritance3
{
    public static void main(String args[])
    {
        Salary s1 = new Salary();
        s1.setSalaray();
        s1.getSalary();
    }    
}
