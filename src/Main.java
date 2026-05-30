import java.util.Scanner;

public class Main {

    public static void main2(String[] args) {

        System.out.println("I like pizza!");
        System.out.print("It's really good!");
        System.out.println(" Buy me pizza!");
        System.out.println("Yes!");

        int age = 26;

        System.out.println("I'm " + age + " years old.");

        double price = 19.99;

        System.out.println("I bought it yesterday per $" + price + ".");

        char grade = 'A';

        System.out.println(grade);

        boolean isStudent = true;

        String result = "You're a student";

        if (isStudent) {
            System.out.println("Congratulations! " + result);
        } else {

            System.out.println("You aren't a student!");
        }


    }

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter your name: ");
        String name = scanner.nextLine();

        System.out.println("Hello, " + name + ". Welcome!");

        double width = 0;
        double height = 0;
        double area = 0;

        System.out.print("Enter width: ");
        width = scanner.nextDouble();

        System.out.print("Enter height: ");
        height = scanner.nextDouble();

        area = height * width;

        System.out.print("The area is: " + area);

        scanner.close();
    }
}
