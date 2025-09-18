import java.util.*;
class Bill1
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
            bill = ((100*7) + (units-100)*8);
        }
        else if(units>200 && units<=300)
        {
            bill = ((100*7) + (100*8) + (units-200)*10);
        }
        else
        {
            bill = ((100*7) + (100*8) + (100*10)+ (units-300)*12);
        }

        System.out.println("Total Light Bill : " + bill);
        
        sc.close();

    }
}