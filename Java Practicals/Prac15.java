import java.util.*;
class Prac15 {
  public static void main(String[] args) 
  {
    Scanner sc = new Scanner(System.in);
        System.out.println("Enter Principle Amount:");
        double principle = sc.nextDouble();

        System.out.println("Enter Rate Of Interest:");
        double rate = sc.nextDouble();

        System.out.println("Enter Time(Years):");
        double time = sc.nextDouble();
  
        double SI=(principle*rate*time)/100;
        
        double tot= (principle+SI) ;
        
        System.out.println("Principle Amount:" + principle);
        System.out.println("Simple Interest: " + SI);
        System.out.println("Total Amount With Interest: " + tot);

        sc.close();
  }
}