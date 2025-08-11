public class Main {
    public static void main(String[] args) {
        Alumno alumno1 = new Alumno("Alejandro", "Rios", "Garcia", 19, "20243ds144", "3E", true);
        System.out.println("Alumno 1: " + alumno1.nombre);
        alumno1.saludar();

        Maestro maestro = new Maestro("Funated", "Jeringas", "Arellano", 26, "funated@utex.mx", "Programación", "Ingeniería en Sistemas");
        System.out.println("Maestro creado con exito.");
        maestro.saludar();
    }
}
