import java.util.Scanner;

 public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        double celsius = 0;
        boolean valid = false;

        do {
            System.out.print("Enter temperature in Celsius: ");
            if (in.hasNextDouble()) {
                celsius = in.nextDouble();
                valid = true;
            } else {
                String trash = in.next();
                System.out.println("Invalid input: " + trash + ". Please enter a number.");
            }
            in.nextLine();
        } while (!valid);

        double fahrenheit = (celsius * 9 / 5) + 32;
        System.out.println("The temperature in Fahrenheit is: " + fahrenheit);
    }
}