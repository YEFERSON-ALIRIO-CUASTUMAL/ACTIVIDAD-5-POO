import java.util.ArrayList;

public class Hotel {

    private ArrayList<Habitacion> habitaciones;

    public Hotel() {

        habitaciones = new ArrayList<>();

        for (int i = 1; i <= 10; i++) {

            double precio;

            if (i <= 5) {
                precio = 120000;
            } else {
                precio = 160000;
            }

            habitaciones.add(new Habitacion(i, precio));
        }
    }

    public ArrayList<Habitacion> getHabitaciones() {
        return habitaciones;
    }

    public Habitacion buscarHabitacion(int numero) {

        for (Habitacion habitacion : habitaciones) {

            if (habitacion.getNumero() == numero) {
                return habitacion;
            }
        }

        return null;
    }
}