import java.util.Scanner;

public class ColorRange {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Ingresa un codigo de longitud de onda (nm): ");
        double longitudOnda = scanner.nextDouble();

        String color;

        if (longitudOnda >= 380 && longitudOnda < 450) {
            color = "Violeta";
        } else if (longitudOnda >= 450 && longitudOnda < 495) {
            color = "Azul";
        } else if (longitudOnda >= 495 && longitudOnda < 570) {
            color = "Verde";
        } else if (longitudOnda >= 570 && longitudOnda < 590) {
            color = "Amarillo";
        } else if (longitudOnda >= 590 && longitudOnda < 620) {
            color = "Naranja";
        } else if (longitudOnda >= 620 && longitudOnda < 750) {
            color = "Rojo";
        } else {
            color = null;
        }

        if (color != null) {
            System.out.println("El color es " + color);
        } else {
            System.out.println("La longitud de onda ingresada no es parte del espectro visible");
        }
    }
}
