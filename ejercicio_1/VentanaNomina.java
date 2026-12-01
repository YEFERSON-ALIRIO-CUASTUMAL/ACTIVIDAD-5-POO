import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class VentanaNomina extends JFrame {

    public VentanaNomina(ListaEmpleados lista) {

        setTitle("Nomina de empleados");
        setSize(600, 350);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        String[] columnas = {
            "Nombre", "Apellidos", "Salario mensual"
        };

        DefaultTableModel modelo =
            new DefaultTableModel(columnas, 0) {

                @Override
                public boolean isCellEditable(int fila, int columna) {
                    return false;
                }
            };

        for (Empleado empleado : lista.getEmpleados()) {

            modelo.addRow(new Object[]{
                empleado.getNombre(),
                empleado.getApellidos(),
                String.format("$ %,.2f", empleado.calcularSalario())
            });
        }

        JTable tabla = new JTable(modelo);

        JLabel total = new JLabel(
            String.format("Total nomina: $ %,.2f",
                lista.calcularNomina())
        );

        total.setFont(new Font("Arial", Font.BOLD, 16));

        total.setBorder(
            BorderFactory.createEmptyBorder(15, 15, 15, 15)
        );

        add(new JScrollPane(tabla), BorderLayout.CENTER);
        add(total, BorderLayout.SOUTH);
    }
}