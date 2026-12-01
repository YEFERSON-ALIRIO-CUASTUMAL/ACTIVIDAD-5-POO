import javax.swing.*;
import java.awt.*;

public class VentanaHotel extends JFrame {

    private Hotel hotel = new Hotel();

    public VentanaHotel() {

        setTitle("Sistema de Gestion Hotelera");
        setSize(650, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JMenuBar barra = new JMenuBar();
        JMenu menu = new JMenu("Hotel");

        JMenuItem consultar =
            new JMenuItem("Consultar habitaciones");

        JMenuItem salida =
            new JMenuItem("Salida de huespedes");

        menu.add(consultar);
        menu.add(salida);

        barra.add(menu);
        setJMenuBar(barra);

        JPanel panel = new JPanel(new GridLayout(3, 1));

        JLabel titulo = new JLabel(
            "SISTEMA DE GESTION HOTELERA",
            SwingConstants.CENTER
        );

        titulo.setFont(new Font("Arial", Font.BOLD, 24));

        JLabel informacion = new JLabel(
            "Administracion de habitaciones y huespedes",
            SwingConstants.CENTER
        );

        JLabel mensaje = new JLabel(
            "Seleccione una opcion del menu Hotel",
            SwingConstants.CENTER
        );

        panel.add(titulo);
        panel.add(informacion);
        panel.add(mensaje);

        add(panel);

        consultar.addActionListener(e ->
            new VentanaHabitaciones(hotel).setVisible(true)
        );

        salida.addActionListener(e -> seleccionarSalida());
    }

    private void seleccionarSalida() {

        String dato = JOptionPane.showInputDialog(
            this, "Numero de habitacion:"
        );

        if (dato == null) {
            return;
        }

        try {

            int numero = Integer.parseInt(dato.trim());

            Habitacion habitacion =
                hotel.buscarHabitacion(numero);

            if (habitacion == null) {

                JOptionPane.showMessageDialog(this,
                    "La habitacion no existe.");
                return;
            }

            if (habitacion.estaDisponible()) {

                JOptionPane.showMessageDialog(this,
                    "La habitacion no esta ocupada.");
                return;
            }

            new VentanaSalida(habitacion).setVisible(true);

        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(this,
                "Ingrese un numero valido.");
        }
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            new VentanaHotel().setVisible(true);
        });
    }
}