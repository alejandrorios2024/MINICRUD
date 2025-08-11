import javax.swing.JOptionPane;

public class Input01 {
    public static void main(String[] args) {
        String userInput = JOptionPane.showInputDialog("Ingresa algo aqui:");

        System.out.println("El usuario ingreso: " + userInput);

        JOptionPane.showMessageDialog(null, "Has escrito: " + userInput);
    }
}