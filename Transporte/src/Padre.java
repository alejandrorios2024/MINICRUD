public class Padre {
    protected String color;
    protected int anio;
    protected String modelo;

    public Padre(String color, int anio, String modelo) {
        this.color = color;
        this.anio = anio;
        this.modelo = modelo;

    }
    public void imprimir() {
        System.out.println("viajas en este transporte "  );
    }

}
