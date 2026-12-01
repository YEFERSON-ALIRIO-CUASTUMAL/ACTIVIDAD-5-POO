import javax.swing.*;
import java.awt.*;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.time.format.DateTimeParseException;
import javax.swing.event.DocumentListener;
import javax.swing.event.DocumentEvent;

public class VentanaSalida extends JFrame {

    private Habitacion habitacion;
    private Huesped huesped;

    private JTextField fechaSalida = new JTextField();

    private JLabel dias = new JLabel("0");
    private JLabel total = new JLabel("$ 0");

    private JButton calcular = new JButton("Calcular total");
    private JButton registrar = new JButton("Registrar salida");

    public VentanaSalida(Habitacion habitacion) {

        this.habitacion = habitacion;
        this.huesped = habitacion.getHuesped();

        setTitle("Salida de huesped");
        setSize(500, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        JPanel panel = new JPanel(new GridLayout(8, 2, 10, 10));

        panel.setBorder(
            BorderFactory.createEmptyBorder(20, 20, 20, 20)
        );

        panel.add(new JLabel("Habitacion:"));
        panel.add(new JLabel(
            String.valueOf(habitacion.getNumero())
        ));

        panel.add(new JLabel("Huesped:"));
        panel.add(new JLabel(
            huesped.getNombre() + " " + huesped.getApellidos()
        ));

        panel.add(new JLabel("Fecha de ingreso:"));
        panel.add(new JLabel(
            huesped.getFechaIngreso().toString()
        ));

        panel.add(new JLabel("Fecha salida (AAAA-MM-DD):"));
        panel.add(fechaSalida);

        panel.add(new JLabel("Dias de alojamiento:"));
        panel.add(dias);

        panel.add(new JLabel("Total a pagar:"));
        panel.add(total);

        calcular.setEnabled(false);
        registrar.setEnabled(false);

        panel.add(calcular);
        panel.add(registrar);

        JButton cancelar = new JButton("Cancelar");

        panel.add(cancelar);
        panel.add(new JLabel(""));

        fechaSalida.getDocument().addDocumentListener(
            new DocumentListener() {

                public void insertUpdate(DocumentEvent e) {
                    validarFecha();
                }

                public void removeUpdate(DocumentEvent e) {
                    validarFecha();
                }

                public void changedUpdate(DocumentEvent e) {
                    validarFecha();
                }
            }
        );

        calcular.addActionListener(e -> calcularTotal());
        registrar.addActionListener(e -> registrarSalida());
        cancelar.addActionListener(e -> dispose());

        add(panel);
    }

    private void validarFecha() {

        registrar.setEnabled(false);
        calcular.setEnabled(false);

        dias.setText("0");
        total.setText("$ 0");

        try {

            LocalDate salida = LocalDate.parse(
                fechaSalida.getText().trim()
            );

            calcular.setEnabled(
                salida.isAfter(huesped.getFechaIngreso())
            );

        } catch (DateTimeParseException e) {
            calcular.setEnabled(false);
        }
    }

    private void calcularTotal() {

        LocalDate salida = LocalDate.parse(
            fechaSalida.getText().trim()
        );

        long cantidadDias = ChronoUnit.DAYS.between(
            huesped.getFechaIngreso(), salida
        );

        double valorTotal =
            cantidadDias * habitacion.getPrecioDia();

        dias.setText(String.valueOf(cantidadDias));

        total.setText(
            String.format("$ %,.0f", valorTotal)
        );

        registrar.setEnabled(true);
    }

    private void registrarSalida() {

        if (habitacion.getHuesped() != huesped) {

            JOptionPane.showMessageDialog(this,
                "El registro de la habitacion ha cambiado.");

            dispose();
            return;
        }

        habitacion.liberar();

        JOptionPane.showMessageDialog(this,
            "Salida registrada correctamente."
            + "\nLa habitacion esta disponible.");

        dispose();
    }
}