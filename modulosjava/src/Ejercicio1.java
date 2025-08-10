import java.util.Scanner;

public class Ejercicio1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Ingresa tu edad: ");
        int edad = scanner.nextInt();

        boolean drivingUnderAge = false;

        if (edad <= 18) {
            drivingUnderAge = true;
        }

        System.out.println("Esta manejando siendo menor de edad? " + drivingUnderAge);
    }
}
