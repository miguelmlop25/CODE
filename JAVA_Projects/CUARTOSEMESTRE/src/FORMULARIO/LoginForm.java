package FORMULARIO;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class LoginForm extends JFrame implements ActionListener {

    // Componentes
    private JLabel userLabel, passLabel;
    private JTextField userTextField;
    private JPasswordField passTextField;
    private JButton loginButton;

    // Constructor
    public LoginForm() {
        // Configuración de la ventana
        setTitle("Inicio de Sesión");
        setSize(300, 150);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        // Inicialización de componentes
        userLabel = new JLabel("Usuario:");
        passLabel = new JLabel("Contraseña:");
        userTextField = new JTextField();
        passTextField = new JPasswordField();
        loginButton = new JButton("Ingresar");

        // Configuración de layout
        setLayout(new GridLayout(3, 2));

        // Agregar componentes a la ventana
        add(userLabel);
        add(userTextField);
        add(passLabel);
        add(passTextField);
        add(new JLabel());
        add(loginButton);

        // Agregar ActionListener al botón de inicio de sesión
        loginButton.addActionListener(this);

        // Hacer visible la ventana
        setVisible(true);
    }

    // Método de ActionListener para el botón de inicio de sesión
    @Override
    public void actionPerformed(ActionEvent e) {
        String user = userTextField.getText();
        String pass = String.valueOf(passTextField.getPassword());

        // Verificación de usuario y contraseña
        if (user.equals("admin") && pass.equals("password")) {
            JOptionPane.showMessageDialog(this, "Inicio de sesión exitoso!");
        } else {
            JOptionPane.showMessageDialog(this, "Usuario o contraseña incorrectos.");
        }
    }

    // Método principal
    public static void main(String[] args) {
        LoginForm loginForm = new LoginForm();
    }
}
