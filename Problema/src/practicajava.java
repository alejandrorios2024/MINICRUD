import java.util.Scanner;

public class practicajava {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Inserta tu nombre: ");
        String name = scanner.nextLine();

        System.out.print("Inserta tu comida favorita: ");
        String meal = scanner.nextLine();
        System.out.print("Inserta el nombre de tu mejor amigo: ");
        String friend = scanner.nextLine();

        System.out.print("Cual es tu color favorito? ");
        String colour = scanner.nextLine();

        System.out.print("Inserta tu edad: ");
        int age = scanner.nextInt();
        scanner.nextLine(); // Consume el salto de linea pendiente

        System.out.print("Inserta una profundidad: ");
        double depth = scanner.nextDouble();
        scanner.nextLine(); // Consume el salto de linea pendiente

        System.out.print("Inserta el nombre de un animal: ");
        String animal = scanner.nextLine();

        System.out.print("Inserta tu ciudad: ");
        String city = scanner.nextLine();

        System.out.print("Inserta un pais: ");
        String country = scanner.nextLine();

        System.out.print("Inserta el nombre de tu madre: ");
        String mother = scanner.nextLine();

        System.out.print("Inserta el nombre de un hotel: ");
        String hotel = scanner.nextLine();

        System.out.print("Inserta el numero de emergencia: ");
        int emergency = scanner.nextInt();
        scanner.nextLine(); 

        int futureAge = age + 10;

        System.out.print("\n");

        System.out.println("Habia una vez una persona llamada " + name + ", que vivia en la ciudad " + city + ".");
        System.out.println("A sus " + age + " anos, " + name + " viajo a " + country + " con " + friend + ".");
        System.out.println("Su destino llamo a " + mother + " su madre.");
        System.out.println("Estaba tan emocionada por su viaje, que olvido empacar " + meal + ", " + colour + ", y " + animal + ".");
        System.out.println("Al llegar al hotel " + hotel + ", comenzo a desempacar su maleta, pero no encontro a " + animal + ". (¡no hubo bano!)");
        System.out.println("Salio rapidamente de la habitacion, y llamo al " + emergency + " en cuanto llegaron los de emergencias y revisaron el " + depth + " m. de profundidad, y encontraron una hoja de \"depredadores de profundidad\".");
        System.out.println("Diez anos despues, a los " + futureAge + " anos, regreso al mismo hotel, y esta vez no se encontro a ningun animal. \"¡¡¡Increiblemente esa\" \" esta termina historia!!!");
    }
}