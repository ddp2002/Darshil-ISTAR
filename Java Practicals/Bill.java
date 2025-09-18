import java.util.*;
class Bill
{
    public static void main(String[] args)
    {
        int units;
        Scanner sc = new Scanner(System.in);
        double bill=0;
        
        System.out.println("Enter No. Of Units:");
        units=sc.nextInt();

        if(units<=100)
        {
            bill = (units*7);
        }
        else if(units>100 && units<=200)
        {
            bill = (units*8);
        }
        else if(units>200 && units<=300)
        {
            bill = (units*10);
        }
        else
        {
            bill = (units*12);
        }

        System.out.println("Total Light Bill : " + bill);
        
        sc.close();

    }
}