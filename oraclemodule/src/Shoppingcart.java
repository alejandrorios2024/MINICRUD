public class Shoppingart {
    String ownerName;
    int itemCount;
    String cartMessage;

    public void printMessage() {
        System.out.println(cartMessage);
    }

    public static void main(String[] args) {
        ShoppingCart myCart = new ShoppingCart();

        myCart.ownerName = "Juan Perez";
        myCart.itemCount = 5;
        myCart.cartMessage = "El carrito de " + myCart.ownerName + " contiene " + myCart.itemCount + " articulos.";

        System.out.println("--- Informacion del Carrito de Compras ---");
        System.out.println("Dueño del carrito: " + myCart.ownerName);
        System.out.println("Cantidad de articulos: " + myCart.itemCount);
        myCart.printMessage();
        System.out.println("------------------------------------------");

        ShoppingCart anotherCart = new ShoppingCart();
        anotherCart.ownerName = "Maria Gomez";
        anotherCart.itemCount = 2;
        anotherCart.cartMessage = "Este es el carrito de " + anotherCart.ownerName + ". Tiene " + anotherCart.itemCount + " cosas.";

        System.out.println("\n--- Informacion del Segundo Carrito ---");
        System.out.println("Dueño del carrito: " + anotherCart.ownerName);
        System.out.println("Cantidad de articulos: " + anotherCart.itemCount);
        anotherCart.printMessage();
        System.out.println("------------------------------------------");
    }
}