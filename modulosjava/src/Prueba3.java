public class Prueba3 {
    public static void main(String[] args) {
        Prueba3 calc = new Prueba3();

        double[] precios = {10, 12, 9, 8, 7, 15, 11, 30};
        String[] nombres = {"Ana", "Luis", "Carlos", "Marta", "Alex", "Lucía", "Pedro", "Sofia"};
        double impuesto = 0.05;
        double propina = 0.15;

        double[] totales = new double[precios.length];

        for (int i = 0; i < precios.length; i++) {
            totales[i] = calc.findTotal(precios[i], impuesto, propina, nombres[i]);
        }

        double totalNoPagado = totales[7] + totales[4];

        int numPagadores = precios.length - 2;

        double extraPorPersona = totalNoPagado / numPagadores;

        // 5. Mostrar cuánto paga cada uno con la redistribución
        double totalMesa = 0.0;
        for (int i = 0; i < precios.length; i++) {
            if (i == 4 || i == 7) {
                // Alex y Sofía no pagan
                System.out.printf("%s: No paga (costo cubierto por otros)\n", nombres[i]);
            } else {
                double nuevoTotal = totales[i] + extraPorPersona;
                System.out.printf("%s: Total a pagar con redistribución: $%.2f\n", nombres[i], nuevoTotal);
                totalMesa += nuevoTotal;
            }
        }

        System.out.printf("Total a pagar de toda la mesa (con impuesto y propina): $%.2f\n", totalMesa);
    }

    public double findTotal(double precio, double impuesto, double propina, String name) {
        double totalImpuesto = precio * impuesto;
        double totalPropina = precio * propina;
        return precio + totalImpuesto + totalPropina;
    }
}
