import java.util.Random; // Necesario para la simulación de dados

public class Computer {

    public double fToC(double degreesF) {
        double celsius = (5.0 / 9.0) * (degreesF - 32);
        return celsius;
    }

    public double hypotenuse(int a, int b) {
        double sideA = a;
        double sideB = b;
        double hipotenusaCuadrado = (sideA * sideA) + (sideB * sideB);
        double hipotenusa = Math.sqrt(hipotenusaCuadrado);
        return hipotenusa;
    }

    public int roll() {
        Random random = new Random();
        int die1 = random.nextInt(6) + 1; // Genera un número entre 1 y 6 para el dado 1
        int die2 = random.nextInt(6) + 1; // Genera un número entre 1 y 6 para el dado 2
        int sum = die1 + die2;
        System.out.println("El primer dado cayó en: " + die1);
        System.out.println("El segundo dado cayó en: " + die2);
        return sum;
    }
}