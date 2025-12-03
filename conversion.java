import java.util.Scanner;

public class conversion {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Please enter Fahrenheit degree: ");
        double fahrenheit = scanner.nextDouble();

        double celsius = (fahrenheit - 32) * 5 / 9;

        System.out.print("Celsius: " + celsius);

        scanner.close();
    }
}
