public class Conversor{

    public static double fahrenheitACelsius(double fahrenheit) {
        double celsius = (5.0 / 9.0) * (fahrenheit - 32);
        return celsius;
    }

    public static void main(String[] args) {
        double tempFahrenheit1 = 68;
        double tempCelsius1 = fahrenheitACelsius(tempFahrenheit1);
        System.out.println(tempFahrenheit1 + "°F es igual a " + tempCelsius1 + "°C");

        double tempFahrenheit2 = 32;
        double tempCelsius2 = fahrenheitACelsius(tempFahrenheit2);
        System.out.println(tempFahrenheit2 + "°F es igual a " + tempCelsius2 + "°C");

        double tempFahrenheit3 = 212;
        double tempCelsius3 = fahrenheitACelsius(tempFahrenheit3);
        System.out.println(tempFahrenheit3 + "°F es igual a " + tempCelsius3 + "°C");

        double tempFahrenheit4 = -4; // -4°F equivale a -20°C
        double tempCelsius4 = fahrenheitACelsius(tempFahrenheit4);
        System.out.println(tempFahrenheit4 + "°F es igual a " + tempCelsius4 + "°C");
    }
}