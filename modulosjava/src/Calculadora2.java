public class Calculadora2 {
    double impuesto;
    double propina;
    double precioOriginal;

    public void calcularTotal() {
        double total = precioOriginal * (1 + impuesto + propina);
        System.out.printf("Total a pagar: $%.2f\n", total);
    }
}
