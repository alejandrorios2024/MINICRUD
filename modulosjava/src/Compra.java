public class Compra {
    public static void main(String[] args) {
        String custName = "Juan Perez";

        int spaceIdx = custName.indexOf(" ");

        String firstName = custName.substring(0, spaceIdx);

        System.out.println("First name: " + firstName);
    }
}
