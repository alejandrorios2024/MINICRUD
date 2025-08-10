import java.util.Scanner;

public class TrafficLightSwitch {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Ingresa un codigo de color (1=rojo, 2=verde, 3=amarillo): ");
        int currentColor = scanner.nextInt();

        String nextColor;

        switch (currentColor) {
            case 1:
                nextColor = "verde";
                break;
            case 2:
                nextColor = "amarillo";
                break;
            case 3:
                nextColor = "rojo";
                break;
            default:
                nextColor = null;
                break;
        }

        if (nextColor != null) {
            System.out.println("El siguiente semaforo es " + nextColor);
        } else {
            System.out.println("Color invalido");
        }
    }
}
