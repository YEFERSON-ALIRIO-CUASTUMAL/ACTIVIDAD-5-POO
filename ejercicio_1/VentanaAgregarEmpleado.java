import javax.swing.*;
import java.awt.*;

public class VentanaAgregarEmpleado extends JFrame {

    private JTextField nombre = new JTextField();
    private JTextField apellidos = new JTextField();

    private JComboBox<String> cargo = new JComboBox<>(
        new String[]{"Directivo", "Estrategico", "Operativo"}
    );

    private JComboBox<String> genero = new JComboBox<>(
        new String[]{"Masculino", "Femenino"}
    );

    private JTextField salarioDia = new JTextField();

    private JSpinner diasTrabajados = new JSpinner(
        new SpinnerNumberModel(1, 1, 31, 1)
    );

    private JTextField otrosIngresos = new JTextField("0");
    private JTextField salud = new JTextField("0");
    private JTextField pension = new JTextField("0");

    private ListaEmpleados lista;

    public VentanaAgregarEmpleado(ListaEmpleados lista) {

        this.lista = lista;

        setTitle("Agregar empleado");
        setSize(450, 450);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        JPanel panel = new JPanel(new GridLayout(10, 2, 10, 10));

        panel.setBorder(
            BorderFactory.createEmptyBorder(20, 20, 20, 20)
        );

        panel.add(new JLabel("Nombre:"));
        panel.add(nombre);

        panel.add(new JLabel("Apellidos:"));
        panel.add(apellidos);

        panel.add(new JLabel("Cargo:"));
        panel.add(cargo);

        panel.add(new JLabel("Genero:"));
        panel.add(genero);

        panel.add(new JLabel("Salario por dia:"));
        panel.add(salarioDia);

        panel.add(new JLabel("Dias trabajados:"));
        panel.add(diasTrabajados);

        panel.add(new JLabel("Otros ingresos:"));
        panel.add(otrosIngresos);

        panel.add(new JLabel("Pagos por salud:"));
        panel.add(salud);

        panel.add(new JLabel("Aporte pension:"));
        panel.add(pension);

        JButton guardar = new JButton("Guardar");
        JButton cancelar = new JButton("Cancelar");

        panel.add(guardar);
        panel.add(cancelar);

        guardar.addActionListener(e -> guardarEmpleado());
        cancelar.addActionListener(e -> dispose());

        add(panel);
    }

    private void guardarEmpleado() {

        try {

            if (nombre.getText().trim().isEmpty()
                    || apellidos.getText().trim().isEmpty()) {

                JOptionPane.showMessageDialog(this,
                    "Ingrese el nombre y los apellidos.");
                return;
            }

            double salario = Double.parseDouble(salarioDia.getText());
            double ingresos = Double.parseDouble(otrosIngresos.getText());
            double pagoSalud = Double.parseDouble(salud.getText());
            double pagoPension = Double.parseDouble(pension.getText());

            for (double valor : new double[]{
                    salario, ingresos, pagoSalud, pagoPension}) {

                if (!Double.isFinite(valor) || valor < 0) {
                    throw new NumberFormatException();
                }
            }

            Empleado empleado = new Empleado(
                nombre.getText(),
                apellidos.getText(),
                cargo.getSelectedItem().toString(),
                genero.getSelectedItem().toString(),
                salario,
                (Integer) diasTrabajados.getValue(),
                ingresos,
                pagoSalud,
                pagoPension
            );

            lista.agregarEmpleado(empleado);

            JOptionPane.showMessageDialog(this,
                "Empleado registrado correctamente.");

            dispose();

        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(this,
                "Ingrese valores numericos validos.",
                "Error",
                JOptionPane.ERROR_MESSAGE);
        }
    }
}