import java.util.Scanner;

public class Cumplealex {
    public static void main(String[] args) {
        final int NUM_PERSONAS = 8;
        final double IMPUESTO = 0.05;
        final double PROPINA = 0.15;

        Scanner scanner = new Scanner(System.in);
        double[] subtotales = new double[NUM_PERSONAS];
        double totalGeneral = 0;

        System.out.println("=== Cumpleaños de Alex ===");
        System.out.println("Ingresa el subtotal de cada persona (antes de impuestos y propina):");

        for (int i = 0; i < NUM_PERSONAS; i++) {
            System.out.print("Persona " + (i + 1) + ": $");
            subtotales[i] = scanner.nextDouble();
        }

        System.out.println("\n--- Detalles por persona ---");

        for (int i = 0; i < NUM_PERSONAS; i++) {
            double impuesto = subtotales[i] * IMPUESTO;
            double propina = subtotales[i] * PROPINA;
            double total = subtotales[i] + impuesto + propina;

            System.out.printf("Persona %d:\n", i + 1);
            System.out.printf("  Subtotal: $%.2f\n", subtotales[i]);
            System.out.printf("  Impuesto (5%%): $%.2f\n", impuesto);
            System.out.printf("  Propina (15%%): $%.2f\n", propina);
            System.out.printf("  Total a pagar: $%.2f\n\n", total);

            totalGeneral += total;
        }

        System.out.printf("TOTAL GENERAL A PAGAR: $%.2f\n", totalGeneral);
        scanner.close();
    }
}
