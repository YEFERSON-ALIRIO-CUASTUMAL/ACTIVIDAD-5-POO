import javax.swing.*;
import java.awt.*;
import java.io.IOException;

public class VentanaPrincipal extends JFrame {

    private ListaEmpleados lista = new ListaEmpleados();

    public VentanaPrincipal() {

        setTitle("Sistema de Nomina");
        setSize(600, 350);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JMenuBar barraMenu = new JMenuBar();

        JMenu menu = new JMenu("Nomina");

        JMenuItem agregar = new JMenuItem("Agregar empleado");
        JMenuItem calcular = new JMenuItem("Calcular nomina");
        JMenuItem guardar = new JMenuItem("Guardar archivo");
        JMenuItem salir = new JMenuItem("Salir");

        menu.add(agregar);
        menu.add(calcular);
        menu.add(guardar);
        menu.addSeparator();
        menu.add(salir);

        barraMenu.add(menu);

        setJMenuBar(barraMenu);

        JLabel titulo = new JLabel(
            "Sistema de Nomina de Empleados",
            SwingConstants.CENTER
        );

        titulo.setFont(new Font("Arial", Font.BOLD, 22));

        JLabel subtitulo = new JLabel(
            "Seleccione una opcion del menu",
            SwingConstants.CENTER
        );

        JPanel panel = new JPanel(new GridLayout(2, 1));

        panel.add(titulo);
        panel.add(subtitulo);

        add(panel);

        agregar.addActionListener(e ->
            new VentanaAgregarEmpleado(lista).setVisible(true)
        );

        calcular.addActionListener(e ->
            new VentanaNomina(lista).setVisible(true)
        );

        guardar.addActionListener(e -> guardarArchivo());

        salir.addActionListener(e -> System.exit(0));
    }

    private void guardarArchivo() {

        JFileChooser selector = new JFileChooser();

        selector.setDialogTitle("Seleccione una carpeta");

        selector.setFileSelectionMode(
            JFileChooser.DIRECTORIES_ONLY
        );

        int resultado = selector.showSaveDialog(this);

        if (resultado == JFileChooser.APPROVE_OPTION) {

            try {

                lista.guardarArchivo(selector.getSelectedFile());

                JOptionPane.showMessageDialog(this,
                    "Archivo guardado correctamente.");

            } catch (IOException e) {

                JOptionPane.showMessageDialog(this,
                    "Error al guardar el archivo.",
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
            }
        }
    }
}