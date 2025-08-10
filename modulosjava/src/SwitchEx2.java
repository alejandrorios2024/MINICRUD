import java.util.Scanner;

public class SwitchEx2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Ingresa una calificacion (A, B, C): ");
        String input = scanner.nextLine().toUpperCase();

        switch (input) {
            case "A":
                System.out.println("Excelente");
                break;
            case "B":
                System.out.println("Bien hecho");
                break;
            case "C":
                System.out.println("Necesitas mejorar");
                break;
            default:
                System.out.println("Calificacion invalida");
                break;
        }
    }
}
