public class Usuario {
    protected String nombre;
    protected String apellidopaterno;
    protected String apellidomaterno;
    protected int edad;

    public  Usuario(String nombre, String apellidopaterno, String apellidomaterno, int edad) {
        this.nombre = nombre;
        this.apellidopaterno = apellidopaterno;
        this.apellidomaterno = apellidomaterno;
        this.edad = edad;
    }

    public void saludar() {
        System.out.println("HOLA SOY UN USUARIO");
    }


}
