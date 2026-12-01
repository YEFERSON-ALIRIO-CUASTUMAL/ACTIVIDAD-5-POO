import javax.swing.*;
import java.awt.*;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;

public class VentanaIngreso extends JFrame {

    private Habitacion habitacion;
    private VentanaHabitaciones ventanaAnterior;

    private JTextField nombre = new JTextField();
    private JTextField apellidos = new JTextField();
    private JTextField documento = new JTextField();
    private JTextField fechaIngreso = new JTextField();

    public VentanaIngreso(Habitacion habitacion,
                          VentanaHabitaciones ventanaAnterior) {

        this.habitacion = habitacion;
        this.ventanaAnterior = ventanaAnterior;

        setTitle("Registrar ingreso");
        setSize(450, 350);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        JPanel panel = new JPanel(new GridLayout(6, 2, 10, 10));

        panel.setBorder(
            BorderFactory.createEmptyBorder(20, 20, 20, 20)
        );

        panel.add(new JLabel("Habitacion:"));

        panel.add(new JLabel(
            String.valueOf(habitacion.getNumero())
        ));

        panel.add(new JLabel("Nombre:"));
        panel.add(nombre);

        panel.add(new JLabel("Apellidos:"));
        panel.add(apellidos);

        panel.add(new JLabel("Documento:"));
        panel.add(documento);

        panel.add(new JLabel("Fecha (AAAA-MM-DD):"));
        panel.add(fechaIngreso);

        JButton registrar = new JButton("Registrar ingreso");
        JButton cancelar = new JButton("Cancelar");

        panel.add(registrar);
        panel.add(cancelar);

        registrar.addActionListener(e -> registrarIngreso());
        cancelar.addActionListener(e -> dispose());

        add(panel);
    }

    private void registrarIngreso() {

        if (nombre.getText().trim().isEmpty()
                || apellidos.getText().trim().isEmpty()
                || documento.getText().trim().isEmpty()
                || fechaIngreso.getText().trim().isEmpty()) {

            JOptionPane.showMessageDialog(this,
                "Todos los campos son obligatorios.");
            return;
        }

        if (!habitacion.estaDisponible()) {

            JOptionPane.showMessageDialog(this,
                "La habitacion ya esta ocupada.");
            return;
        }

        try {

            LocalDate fecha = LocalDate.parse(
                fechaIngreso.getText().trim()
            );

            Huesped huesped = new Huesped(
                nombre.getText().trim(),
                apellidos.getText().trim(),
                documento.getText().trim(),
                fecha
            );

            habitacion.ocupar(huesped);

            ventanaAnterior.actualizarTabla();

            JOptionPane.showMessageDialog(this,
                "Ingreso registrado correctamente.");

            dispose();

        } catch (DateTimeParseException e) {

            JOptionPane.showMessageDialog(this,
                "Fecha incorrecta. Utilice AAAA-MM-DD.");
        }
    }
}