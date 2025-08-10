public class Ejercicio3 {
    public static void main(String[] args) {
        int age = -5;
        int edadValida = Math.max(age, 0);
        int edadLimitada = Math.min(age, 40);

        System.out.println("Edad original: " + age);
        System.out.println("Edad sin negativos: " + edadValida);
        System.out.println("Edad limitada a 40: " + edadLimitada);
    }
}
