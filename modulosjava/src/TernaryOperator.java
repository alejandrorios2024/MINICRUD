import java.util.Scanner;

public class TernaryOperator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Ingresa tu edad: ");
        int edad = scanner.nextInt();

        String mensaje = (edad >= 18) ? "Eres mayor de edad" : "Eres menor de edad";

        System.out.println(mensaje);
    }
}
