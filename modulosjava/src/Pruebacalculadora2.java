public class Pruebacalculadora2 {
    public static void main(String[] args) {
        Calculadora2 persona1 = new Calculadora2();
        persona1.impuesto = 0.05;
        persona1.propina = 0.15;
        persona1.precioOriginal = 10;
        persona1.calcularTotal();

        Calculadora2 persona2 = new Calculadora2();
        persona2.impuesto = 0.05;
        persona2.propina = 0.15;
        persona2.precioOriginal = 12;
        persona2.calcularTotal();

    }
}
