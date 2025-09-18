import java.util.Scanner;

public class Example {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter your name: ");
        String name = sc.nextLine();

        System.out.print("Enter your age: ");
        int age = sc.nextInt();

        System.out.println("\n--- Output ---");
        System.out.println("Hello, " + name + "!");
        System.out.println("Next year, you will be " + (age + 1) + " years old.");

        if (age % 2 == 0) {
            System.out.println("Your age is even.");
        } else {
            System.out.println("Your age is odd.");
        }

        sc.close();
    }
}