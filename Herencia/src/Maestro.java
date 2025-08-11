public class Maestro extends Usuario {
    protected String correo;
    protected String especialidad;
    protected String materia;

    @Override
    public void saludar() {
        System.out.println(" soy el maestro " +this.nombre + " de la materia" +this.materia + " de la especialidad " +this.especialidad);
    }

    public Maestro(String nombre, String apellidopaterno, String apellidomaterno, int edad,
                   String correo, String materia, String especialidad) {
        super(nombre, apellidopaterno, apellidomaterno, edad);
        this.correo = correo;
        this.especialidad = especialidad;
        this.materia = materia;
    }


}
