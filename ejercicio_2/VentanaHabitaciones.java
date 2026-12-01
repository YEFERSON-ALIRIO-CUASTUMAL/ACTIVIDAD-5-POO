import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class VentanaHabitaciones extends JFrame {

    private Hotel hotel;
    private DefaultTableModel modelo;
    private JTable tabla;

    public VentanaHabitaciones(Hotel hotel) {

        this.hotel = hotel;

        setTitle("Consultar habitaciones");
        setSize(550, 450);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        String[] columnas = {
            "Habitacion", "Precio por dia", "Estado"
        };

        modelo = new DefaultTableModel(columnas, 0) {

            @Override
            public boolean isCellEditable(int fila, int columna) {
                return false;
            }
        };

        tabla = new JTable(modelo);

        tabla.setSelectionMode(
            ListSelectionModel.SINGLE_SELECTION
        );

        actualizarTabla();

        JButton seleccionar =
            new JButton("Seleccionar habitacion");

        JButton actualizar =
            new JButton("Actualizar");

        JButton cerrar =
            new JButton("Cerrar");

        JPanel botones = new JPanel(new FlowLayout());

        botones.add(seleccionar);
        botones.add(actualizar);
        botones.add(cerrar);

        add(new JScrollPane(tabla), BorderLayout.CENTER);
        add(botones, BorderLayout.SOUTH);

        seleccionar.addActionListener(e ->
            seleccionarHabitacion()
        );

        actualizar.addActionListener(e ->
            actualizarTabla()
        );

        cerrar.addActionListener(e -> dispose());
    }

    public void actualizarTabla() {

        modelo.setRowCount(0);

        for (Habitacion habitacion : hotel.getHabitaciones()) {

            modelo.addRow(new Object[]{
                habitacion.getNumero(),
                String.format("$ %,.0f",
                    habitacion.getPrecioDia()),
                habitacion.estaDisponible()
                    ? "Disponible"
                    : "No disponible"
            });
        }
    }

    private void seleccionarHabitacion() {

        int fila = tabla.getSelectedRow();

        if (fila == -1) {

            JOptionPane.showMessageDialog(this,
                "Seleccione una habitacion.");
            return;
        }

        int numero = (Integer) modelo.getValueAt(fila, 0);

        Habitacion habitacion =
            hotel.buscarHabitacion(numero);

        if (!habitacion.estaDisponible()) {

            JOptionPane.showMessageDialog(this,
                "La habitacion esta ocupada.");
            return;
        }

        new VentanaIngreso(habitacion, this).setVisible(true);
    }
}