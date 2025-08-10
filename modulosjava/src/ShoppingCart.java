import java.util.Scanner;

public class ShoppingCart {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Ingresa el precio del articulo: ");
        double precio = scanner.nextDouble();

        System.out.print("Ingresa la cantidad que deseas comprar: ");
        int cantidad = scanner.nextInt();

        boolean fueraDeStock = false;

        String mensaje = "Has comprado ";

        if (cantidad > 1) {
            mensaje += cantidad + " artículos.";
        } else {
            mensaje += cantidad + " artículo.";
        }

        if (cantidad > 5) {
            fueraDeStock = true;
        }

        if (fueraDeStock) {
            System.out.println("Lo sentimos, el articulo no está disponible en este momento.");
        } else {
            System.out.println(mensaje);
            double total = precio * cantidad;
            System.out.println("Costo total: $" + total);
        }
    }
}
