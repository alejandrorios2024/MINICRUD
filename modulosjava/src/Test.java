public class Test {

    public static void main(String[] args) {
        Computer calculos = new Computer();

        double fahrenheitTemp = 100.4; 
        double celsiusTemp = calculos.fToC(fahrenheitTemp);
        System.out.printf("Temp in celsius is %.10f\n", celsiusTemp);
        int side1 = 7;
        int side2 = 8;
        double hipotenusaLength = calculos.hypotenuse(side1, side2);
        System.out.printf("Hypotenuse is %.10f\n", hipotenusaLength);

        int sumOfDice = calculos.roll();
        System.out.println("The sum of the dice values is " + sumOfDice);
    }
}