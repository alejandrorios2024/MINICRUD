public class Tip02 {
    public static void main(String[] args) {
        double[] subtotales = {10, 12, 9, 8, 7, 15, 11, 30};

        System.out.println(subtotales.length);

        for (int i = 0; i < subtotales.length; i++) {
            double total = subtotales[i] * 1.05 * 1.15;
            System.out.printf("person%d: $%.1f\n", i + 1, total);
        }
    }
}
