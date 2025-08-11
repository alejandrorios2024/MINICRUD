public class Chickens01 {
    public static void main(String[] args) {

        System.out.println("--- Escenario 1: eggsPerChicken = 5, chickenCount = 3 ---");

        int eggsPerChicken1 = 5;
        int chickenCount1 = 3;
        int totalEggs1 = 0;

        totalEggs1 += eggsPerChicken1 * chickenCount1;
        System.out.println("Huevos el lunes (Escenario 1): " + totalEggs1);

        totalEggs1 += eggsPerChicken1 * chickenCount1;
        System.out.println("Huevos el martes (Escenario 1): " + (eggsPerChicken1 * chickenCount1));
        System.out.println("Total de huevos hasta el martes (Escenario 1): " + totalEggs1);

        chickenCount1 /= 2;
        totalEggs1 += eggsPerChicken1 * chickenCount1;
        System.out.println("Huevos el miercoles (Escenario 1): " + (eggsPerChicken1 * chickenCount1));
        System.out.println("Total de huevos hasta el miercoles (Escenario 1): " + totalEggs1);

        System.out.println("\n--- Escenario 2: eggsPerChicken = 4, chickenCount = 8 ---");

        int eggsPerChicken2 = 4;
        int chickenCount2 = 8;
        int totalEggs2 = 0;

        totalEggs2 += eggsPerChicken2 * chickenCount2;
        System.out.println("Huevos el lunes (Escenario 2): " + totalEggs2);

        chickenCount2 += 1;
        totalEggs2 += eggsPerChicken2 * chickenCount2;
        System.out.println("Huevos el martes (Escenario 2): " + (eggsPerChicken2 * chickenCount2));
        System.out.println("Total de huevos hasta el martes (Escenario 2): " + totalEggs2);



        chickenCount2 /= 2;
        totalEggs2 += eggsPerChicken2 * chickenCount2;
        System.out.println("Huevos el miercoles (Escenario 2): " + (eggsPerChicken2 * chickenCount2));
        System.out.println("Total de huevos hasta el miercoles (Escenario 2): " + totalEggs2);
    }
}