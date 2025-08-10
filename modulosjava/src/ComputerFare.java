import java.util.Scanner;

public class ComputerFare {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int edad;

        System.out.print("Ingresa tu edad: ");
        edad = scanner.nextInt();

        int tarifa;

        if (edad < 11) {
            tarifa = 3;
        } else if (edad > 11 && edad < 65) {
            tarifa = 5;
        } else {
            tarifa = 3;
        }

        System.out.println("Tu tarifa es: $" + tarifa);
    }
}
