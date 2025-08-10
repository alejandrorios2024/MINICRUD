public class Errores {
    public static void main(String[] args) {
    int numerador = 10;
    int resultado;
    int denominador = 0;
    //esto se pone donde se crea o suponga que el codigo quebrara
    try {
        //intentar realizar division
        resultado = numerador / denominador;
        System.out.println("Resultado: " + resultado);
    }catch(ArithmeticException e) {
        System.out.println("Error: " + e.getMessage());
    }

    System.out.println("HOLA");


    }


}
