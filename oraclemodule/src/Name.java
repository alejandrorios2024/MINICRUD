import javax.swing.JOptionPane;

public class Name {

    public static void main(String[] args) {
        String userName = JOptionPane.showInputDialog(
                null,
                "Cual es tu nombre?",
                "Pregunta 1",
                JOptionPane.QUESTION_MESSAGE
        );

        if (userName != null && !userName.trim().isEmpty()) {
            JOptionPane.showMessageDialog(
                    null,
                    "¡Hola, " + userName + " Bienvenido a tu propia historia.",
                    "Saludos",
                    JOptionPane.INFORMATION_MESSAGE
            );
        } else {
            JOptionPane.showMessageDialog(
                    null,
                    "No ingresaste tu nombre o cancelaste. Hasta luego",
                    "Despedida",
                    JOptionPane.WARNING_MESSAGE
            );
        }
    }
}