class Employee
{
    int eno;
    String ename;
    double salary;
    Employee(int en,String enm,double sal)
    {
        this.eno= en;
        this.ename=enm;
        this.salary=sal;
    }
    void getEmployee()
    {
        System.out.println("Employee No: " + eno);
        System.out.println("Employee Name: " + ename);
        System.out.println("Employee Salary: " + salary);
    }
}
public class Para2
{
    public static void main(String args[])
    {
        Employee e1 = new Employee(6,"Darshil", 7200);
        e1.getEmployee();         
    }
}
