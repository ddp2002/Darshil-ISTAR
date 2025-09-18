import java.util.*;

public class Prac8 {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enters A Numbers You Want To Add: ");
        int n = sc.nextInt();
        int sum = 0;

        for(int i = 1; i <= n; i++) 
        {
            System.out.print("Enter number " + i + ": ");
            int num = sc.nextInt();
            sum = sum + num;
        }

        System.out.println("Total sum is: " + sum);
        sc.close();
    }
}
