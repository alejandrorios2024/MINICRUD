import java.util.Scanner;

public class TrafficLightChecker {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Ingresa un codigo de color (1=rojo, 2=verde, 3=amarillo): ");
        int currentColor = scanner.nextInt();

        String nextColor;

        if (currentColor == 1) {
            nextColor = "verde";
        } else if (currentColor == 2) {
            nextColor = "amarillo";
        } else if (currentColor == 3) {
            nextColor = "rojo";
        } else {
            nextColor = null;
        }

        if (nextColor != null) {
            System.out.println("El siguiente semaforo es " + nextColor);
        } else {
            System.out.println("Color invalido");
        }
    }
}
