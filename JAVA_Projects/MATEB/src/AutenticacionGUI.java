package LPcont;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class AutenticacionGUI {
    private static String usuarioCreado = "";
    private static String contraseñaCreada = "";
    private static String respuestaSeguridad = "";

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> crearRegistro());
    }

    private static void crearRegistro() {
        JFrame frame = new JFrame("Registro de Usuario");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(400, 350);
        frame.setLocationRelativeTo(null);

        JPanel panel = new JPanel(new GridLayout(7, 1, 5, 5));

        JTextField usuarioField = new JTextField();
        JPasswordField contraseñaField = new JPasswordField();
        JPasswordField confirmarContraseñaField = new JPasswordField();
        JTextField seguridadField = new JTextField();
        JButton registrarButton = new JButton("Registrar");

        panel.add(new JLabel("Crea tu nombre de usuario:"));
        panel.add(usuarioField);
        panel.add(new JLabel("Crea tu contraseña:"));
        panel.add(contraseñaField);
        panel.add(new JLabel("Confirma tu contraseña:"));
        panel.add(confirmarContraseñaField);
        panel.add(new JLabel("Respuesta de seguridad (Color favorito):"));
        panel.add(seguridadField);
        panel.add(registrarButton);

        frame.add(panel);
        frame.setVisible(true);

        registrarButton.addActionListener(e -> {
            usuarioCreado = usuarioField.getText().trim();
            String contraseña1 = new String(contraseñaField.getPassword());
            String contraseña2 = new String(confirmarContraseñaField.getPassword());
            respuestaSeguridad = seguridadField.getText().trim();

            if (usuarioCreado.isEmpty()) {
                JOptionPane.showMessageDialog(frame, "Debes crear un usuario.");
            } else if (contraseña1.isEmpty() || contraseña2.isEmpty()) {
                JOptionPane.showMessageDialog(frame, "La contraseña no puede estar vacía.");
            } else if (!contraseña1.equals(contraseña2)) {
                JOptionPane.showMessageDialog(frame, "Las contraseñas no coinciden. Intenta nuevamente.");
            } else {
                contraseñaCreada = contraseña1;
                JOptionPane.showMessageDialog(frame, "¡Usuario registrado exitosamente!");
                frame.dispose();
                iniciarSesion();
            }
        });
    }

    private static void iniciarSesion() {
        JFrame frame = new JFrame("Inicio de Sesión");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(350, 200);
        frame.setLocationRelativeTo(null);

        JPanel panel = new JPanel(new GridLayout(4, 1, 5, 5));

        JTextField usuarioField = new JTextField();
        JPasswordField contraseñaField = new JPasswordField();
        JButton ingresarButton = new JButton("Ingresar");

        panel.add(new JLabel("Usuario:"));
        panel.add(usuarioField);
        panel.add(new JLabel("Contraseña:"));
        panel.add(contraseñaField);
        panel.add(ingresarButton);

        frame.add(panel);
        frame.setVisible(true);

        final int[] intentos = {0};
        final int intentosMaximos = 5;

        ingresarButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String usuarioIngresado = usuarioField.getText().trim();
                String contraseñaIngresada = new String(contraseñaField.getPassword());

                if (!usuarioIngresado.equals(usuarioCreado)) {
                    JOptionPane.showMessageDialog(frame, "Usuario no encontrado. Acceso denegado.");
                    return;
                }

                if (contraseñaIngresada.equals(contraseñaCreada)) {
                    JOptionPane.showMessageDialog(frame, "¡Acceso concedido! Bienvenido.");
                    frame.dispose();
                } else {
                    intentos[0]++;
                    if (intentos[0] >= intentosMaximos) {
                        JOptionPane.showMessageDialog(frame, "Demasiados intentos. Iniciando recuperación...");
                        frame.dispose();
                        recuperarContraseña();
                    } else {
                        JOptionPane.showMessageDialog(frame, "Contraseña incorrecta. Intentos restantes: " + (intentosMaximos - intentos[0]));
                    }
                }
            }
        });
    }

    private static void recuperarContraseña() {
        JFrame frame = new JFrame("Recuperación de Contraseña");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(350, 150);
        frame.setLocationRelativeTo(null);

        JPanel panel = new JPanel(new GridLayout(3, 1, 5, 5));

        JTextField respuestaField = new JTextField();
        JButton verificarButton = new JButton("Verificar");

        panel.add(new JLabel("¿Cuál es tu color favorito?"));
        panel.add(respuestaField);
        panel.add(verificarButton);

        frame.add(panel);
        frame.setVisible(true);

        verificarButton.addActionListener(e -> {
            String respuestaIngresada = respuestaField.getText().trim();

            if (respuestaIngresada.equalsIgnoreCase(respuestaSeguridad)) {
                frame.dispose();
                cambiarContraseña();
            } else {
                JOptionPane.showMessageDialog(frame, "Respuesta incorrecta. Acceso denegado permanentemente.");
                frame.dispose();
            }
        });
    }

    private static void cambiarContraseña() {
        JFrame frame = new JFrame("Cambiar Contraseña");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(400, 200);
        frame.setLocationRelativeTo(null);

        JPanel panel = new JPanel(new GridLayout(4, 1, 5, 5));

        JPasswordField nuevaContraseñaField = new JPasswordField();
        JPasswordField confirmarNuevaContraseñaField = new JPasswordField();
        JButton cambiarButton = new JButton("Cambiar Contraseña");

        panel.add(new JLabel("Nueva contraseña:"));
        panel.add(nuevaContraseñaField);
        panel.add(new JLabel("Confirma nueva contraseña:"));
        panel.add(confirmarNuevaContraseñaField);
        panel.add(cambiarButton);

        frame.add(panel);
        frame.setVisible(true);

        cambiarButton.addActionListener(e -> {
            String nuevaContraseña = new String(nuevaContraseñaField.getPassword());
            String confirmarContraseña = new String(confirmarNuevaContraseñaField.getPassword());

            if (nuevaContraseña.isEmpty() || confirmarContraseña.isEmpty()) {
                JOptionPane.showMessageDialog(frame, "La contraseña no puede estar vacía.");
            } else if (!nuevaContraseña.equals(confirmarContraseña)) {
                JOptionPane.showMessageDialog(frame, "Las contraseñas no coinciden. Intenta de nuevo.");
            } else {
                contraseñaCreada = nuevaContraseña;
                JOptionPane.showMessageDialog(frame, "¡Contraseña cambiada exitosamente! Ahora puedes iniciar sesión.");
                frame.dispose();
                iniciarSesion();
            }
        });
    }
}