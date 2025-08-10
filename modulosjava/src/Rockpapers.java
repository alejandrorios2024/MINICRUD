public class Rockpapers {
    public static void main(String[] args) {
        int veces = 20;

        for (int i = 1; i <= veces; i++) {
            int numero = (int)(Math.random() * 3); // 0, 1 o 2
            String resultado;

            if (numero == 0) {
                resultado = "piedra";
            } else if (numero == 1) {
                resultado = "papel";
            } else {
                resultado = "tijeras";
            }

            System.out.println("Juego " + i + ": " + resultado);
        }
    }
}
