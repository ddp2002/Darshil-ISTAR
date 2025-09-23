import java.util.*;
class University
{
    Scanner sc = new Scanner(System.in);
    int uid;
    String uname;
    void setUniversity()
    {
        System.out.println("Enter University ID: ");
        uid = sc.nextInt();
        sc.nextLine();
        System.out.println("Enter University Name: ");
        uname = sc.nextLine();
    }
    void getUniversity()
    {
        System.out.println("University ID: " + uid);
        System.out.println("University Name : " + uname);

    }
}

class College extends University
{
    int cid;
    String cname;
    
    void setCollege()
    {   
        super.setUniversity();
        System.out.println("Enter College ID: ");
        cid = sc.nextInt();
        sc.nextLine();
        System.out.println("Enter College Name: ");
        sc.nextLine();
    }
    void getCollege()
    {
        super.getUniversity();
        System.out.println("College ID: " + cid);
        System.out.println("College Name: " + cname);
    }
}

class Department extends College
{
    int did;
    String dname;

    void setDepartment()
    {
        super.setCollege();
        System.out.println("Enter Deparment ID: ");
        did = sc.nextInt();
        sc.nextLine();
        System.out.println("Enter Deparment Name: ");
        dname = sc.nextLine();
        sc.close();
    }
    void getDepartment()
    {
        super.getCollege();
        System.out.println("Department ID: " + did);
        System.out.println("Department Name:" + dname);
    }
}

public class MLI1 
{
    public static void main(String args[])
    {
        Department d1 = new Department();
        d1.setDepartment();
        d1.getDepartment();
    }    
}
