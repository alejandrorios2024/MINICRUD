public class Adivina {
    public static void main(String[] args) {
        int veces = 20;

        for (int i = 1; i <= veces; i++) {
            double suerte = Math.random();
            String resultado;

            if (suerte < 0.5) {
                resultado = "cara";
            } else {
                resultado = "cruz";
            }

            System.out.println("Lanzamiento " + i + ": " + resultado + " (valor: " + suerte + ")");
        }
    }
}
