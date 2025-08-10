public class Modificacion3 {
    public static void main(String[] args) {
        Prueba3 calc = new Prueba3();

        double[] precios = {10, 12, 9, 8, 7, 15, 11, 30};
        String[] nombres = {"Ana", "Luis", "Carlos", "Marta", "Jorge", "Lucía", "Pedro", "Sofía"};
        double impuesto = 0.05;
        double propina = 0.15;

        for (int i = 0; i < precios.length; i++) {
            double total = calc.findTotal(precios[i], impuesto, propina, nombres[i]);
            System.out.printf("%s: Total a pagar: $%.2f\n", nombres[i], total);
        }
    }

    public double findTotal(double precio, double impuesto, double propina, String name) {
        double totalImpuesto = precio * impuesto;
        double totalPropina = precio * propina;
        return precio + totalImpuesto + totalPropina;
    }
}
