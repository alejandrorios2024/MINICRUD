public class Tip01 {
    public static void main(String[] args) {
        double[] subtotales = {10, 12, 9, 8, 7, 15, 11, 30};
        double totalGeneral = 0;

        for (int i = 0; i < subtotales.length; i++) {
            double total = subtotales[i] * 1.05 * 1.15;
            System.out.printf("Persona %d%s paga: $%.2f\n", i + 1, (i == 5 ? " (Alex)" : ""), total);
            totalGeneral += total;
        }

        System.out.printf("\nTotal general a pagar: $%.2f\n", totalGeneral);
    }
}
