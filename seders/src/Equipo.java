import java.util.Scanner;

public class Equipo {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String nombre;
        int anio;
        int torneosLocales;
        int copas;
        int torneosInternacionales;

        System.out.println("Escribe el nombre del equipo:");
        nombre = sc.nextLine();

        do {
            System.out.println("Escribe el año de creacion (mayor que cero):");
            while (!sc.hasNextInt()) {
                System.out.println(" Entrada invalida. Por favor ingresa un numero entero para el anio:");
                sc.next();
            }
            anio = sc.nextInt();
            sc.nextLine();
            if (anio <= 0) {
                System.out.println(" Anio no valido. Intenta de nuevo.");
            }
        } while (anio <= 0);

        torneosLocales = leerEnteroNoNegativo(sc, "Cuantos torneos locales ha ganado?");
        copas = leerEnteroNoNegativo(sc, "Cuantas copas ha ganado tu equipo?");
        torneosInternacionales = leerEnteroNoNegativo(sc, "Cuantos torneos internacionales ha ganado?");


        System.out.println("\n--- Datos del equipo ---");
        System.out.println("Nombre: " + nombre);
        System.out.println("Año de creación: " + anio);
        System.out.println("Torneos locales: " + torneosLocales);
        System.out.println("Copas: " + copas);
        System.out.println("Torneos internacionales: " + torneosInternacionales);

        sc.close();
    }

    private static int leerEnteroNoNegativo(Scanner sc, String mensaje) {
        int valor;
        do {
            System.out.println(mensaje);
            while (!sc.hasNextInt()) {
                System.out.println(" Entrada invalida. Por favor ingresa un numero entero:");
                sc.next();
            }
            valor = sc.nextInt();
            sc.nextLine();
            if (valor < 0) {
                System.out.println(" El numero no puede ser negativo. Intenta de nuevo.");
            }
        } while (valor < 0);
        return valor;
    }
}
