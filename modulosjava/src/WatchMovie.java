import java.util.Scanner;

public class WatchMovie {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Ingresa el precio de la pelicula: ");
        double precio = scanner.nextDouble();

        System.out.print("Ingresa la calificacion de la pelicula (1 a 5): ");
        int calificacion = scanner.nextInt();

        if (precio >= 12 && calificacion == 5) {
            System.out.println("Estoy interesado en ver la pelicula");
        } else {
            System.out.println("No estoy interesado en ver la pelicula");
        }
    }
}
