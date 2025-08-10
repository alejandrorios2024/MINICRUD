import java.util.Scanner;

public class StringEquality {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String nombre;

        System.out.print("Ingresa tu nombre: ");
        nombre = scanner.nextLine();

        if (nombre.equals("Moe")) {
            System.out.println("Eres el rey del rock and roll");
        } else {
            System.out.println("No eres el rey");
        }
    }
}
