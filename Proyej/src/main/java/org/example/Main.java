package org.example;

import java.security.MessageDigest;
import java.sql.*;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // Ruta del wallet (para conectarte a Oracle Cloud)
        String walletPath = "C:\\Users\\PC\\IdeaProjects\\Proyej\\src\\main\\resources\\Wallet";
        System.setProperty("oracle.net.tns_admin", walletPath);

        // Datos para conectarse a la base de datos
        String jdbcUrl = "jdbc:oracle:thin:@ukdzbo3innfzwfbs_high";
        String usuarioBD = "ADMIN";
        String contrasenaBD = "ALEJANDRO2006ac$";

        // Pedir correo y contraseña al usuario
        Scanner entrada = new Scanner(System.in);
        System.out.print("Correo: ");
        String correoIngresado = entrada.nextLine();
        System.out.print("Contrasena: ");
        String contrasenaIngresada = entrada.nextLine();
        entrada.close();

        try {
            // Cargar el driver de Oracle
            Class.forName("oracle.jdbc.OracleDriver");

            // Conectar a la base de datos
            Connection conexion = DriverManager.getConnection(jdbcUrl, usuarioBD, contrasenaBD);
            System.out.println(" Conexion exitosa a la base de datos.");

            String sqlUsuario = "SELECT ID_USUARIO FROM USUARIOS WHERE CORREO = ?";
            PreparedStatement stmtUsuario = conexion.prepareStatement(sqlUsuario);
            stmtUsuario.setString(1, correoIngresado);
            ResultSet resultadoUsuario = stmtUsuario.executeQuery();

            if (resultadoUsuario.next()) {
                int idUsuario = resultadoUsuario.getInt("ID_USUARIO");

                String sqlContrasena = "SELECT HASH_CONTRASENA FROM CONTRASENAS WHERE ID_USUARIO = ? ORDER BY FECHA_CREACION DESC FETCH FIRST 1 ROWS ONLY";
                PreparedStatement stmtContrasena = conexion.prepareStatement(sqlContrasena);
                stmtContrasena.setInt(1, idUsuario);
                ResultSet resultadoContrasena = stmtContrasena.executeQuery();

                if (resultadoContrasena.next()) {
                    String hashGuardado = resultadoContrasena.getString("HASH_CONTRASENA");
                    String hashIngresado = generarSHA256(contrasenaIngresada);

                    if (hashGuardado.trim().equalsIgnoreCase(hashIngresado.trim())) {
                        System.out.println(" Bienvenido al sistema.");
                    } else {
                        System.out.println(" Contrasena incorrecta.");
                    }
                } else {
                    System.out.println(" Este usuario no tiene contrasena registrada.");
                }

                resultadoContrasena.close();
                stmtContrasena.close();

            } else {
                System.out.println(" Correo no encontrado.");
            }

            resultadoUsuario.close();
            stmtUsuario.close();
            conexion.close();

        } catch (Exception e) {
            System.out.println(" Error al validar credenciales:");
            e.printStackTrace();
        }
    }

    public static String generarSHA256(String texto) throws Exception {
        MessageDigest md = MessageDigest.getInstance("SHA-256");
        byte[] hashBytes = md.digest(texto.getBytes("UTF-8"));

        StringBuilder sb = new StringBuilder();
        for (byte b : hashBytes) {
            sb.append(String.format("%02x", b));
        }
        return sb.toString();
    }
}
