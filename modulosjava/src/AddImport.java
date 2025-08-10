import javax.swing.JLabel;
import java.util.*;

public class AddImport {
    public static void main(String[] args) {
        JLabel label = new JLabel("Hola mundo");

        ArrayList<String> lista = new ArrayList<>();
        HashMap<String, Integer> mapa = new HashMap<>();
        Date fecha = new Date();

        lista.add("Ejemplo");
        mapa.put("clave", 123);

        System.out.println(label.getText());
        System.out.println("Lista: " + lista);
        System.out.println("Mapa: " + mapa);
        System.out.println("Fecha: " + fecha);
    }
}
