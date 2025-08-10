import java.util.Scanner;

public class ChkOddEven {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a number (1-10): ");
        int num = scanner.nextInt();

        if (num >= 1 && num <= 10) {
            if (num % 2 == 0) {
                System.out.println("El numero es par " + num);
            } else {
                System.out.println("El numero es impar" + num);
            }
        } else {
            System.out.println("Numero fuera de rango");
        }
    }
}
