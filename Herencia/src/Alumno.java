public class Alumno extends Usuario{
    protected String matricula;
    protected String gradoGrupo;
    protected boolean activo  ;

    public Alumno( String nombre, String apellidopaterno, String apellidomaterno, int edad, String matricula, String gradoGrupo, boolean activo ) {
        super(nombre, apellidopaterno, apellidomaterno, edad);
        this.matricula = nombre;
        this.gradoGrupo = gradoGrupo;
        this.activo = activo;
    }

    @Override
    public void saludar() {
        super.saludar();
            System.out.println("el alumno: " + this.nombre  +" te saluda");

    }
}
