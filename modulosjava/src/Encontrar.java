public class Encontrar {
    double tax;
    double tip;
    double originalPrice;


    public void findTotal() {
        double total = originalPrice * (1 + tax + tip);
        System.out.printf("Total a pagar: $%.2f\n", total);
    }
}
