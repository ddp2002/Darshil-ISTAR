import java.util.*;

class Employee 
{
    int eno;
    String name;
    double basic, hra, ta, da, it;
    int pf;
    double total;

    Employee() 
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Employee No:");
        eno = sc.nextInt();
        sc.nextLine(); 
        System.out.println("Enter Employee Name:");
        name = sc.nextLine();
        System.out.println("Enter Basic Salary:");
        basic = sc.nextDouble();
        sc.close();
    }

    void calculate() 
    {
        hra = basic * 10 / 100;
        ta = basic * 2 / 100;
        da = basic * 55 / 100;
        it = basic * 5 / 100;
        pf = 1800;
        total = basic + hra + ta + da - pf - it;
    }

    void getEmployee() 
    {
        System.out.println("---------Employee Data----------");
        System.out.println("--------------------------------");
        System.out.println("Employee Name: " + name);
        System.out.println("Employee No.: " + eno);
        System.out.println("Employee Basic Salary: " + basic);
        System.out.println("House Rent Allownce: " + hra);
        System.out.println("Travel Allownce: " + ta);
        System.out.println("Dearness Allownce: " + da);
        System.out.println("Provident Fund: " + pf);
        System.out.println("Employee Total Salary: " + total);
        System.out.println("--------------------------------");
    }
}

public class Con1 
{
    public static void main(String[] args) 
    {
        Employee e1 = new Employee();
        e1.calculate(); 
        e1.getEmployee();
    }
}
