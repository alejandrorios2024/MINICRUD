public class Calculo {
    public static double calcularHipotenusa(double lado1, double lado2) {

        double hipotenusaCuadrado = (lado1 * lado1) + (lado2 * lado2);

        double hipotenusa = Math.sqrt(hipotenusaCuadrado);
        return hipotenusa;
    }

    public static void main(String[] args) {
        double catetoA = 3.0;
        double catetoB = 4.0;
        double hipotenusa1 = calcularHipotenusa(catetoA, catetoB);
        System.out.println("Los catetos son " + catetoA + " y " + catetoB + ". La hipotenusa es: " + hipotenusa1); // Debería imprimir 5.0

        double catetoC = 7.0;
        double catetoD = 7.0;
        double hipotenusa2 = calcularHipotenusa(catetoC, catetoD);
        System.out.println("Los catetos son " + catetoC + " y " + catetoD + ". La hipotenusa es: " + hipotenusa2);

        double catetoE = 5.5;
        double catetoF = 8.2;
        double hipotenusa3 = calcularHipotenusa(catetoE, catetoF);
        System.out.println("Los catetos son " + catetoE + " y " + catetoF + ". La hipotenusa es: " + hipotenusa3);
    }
}