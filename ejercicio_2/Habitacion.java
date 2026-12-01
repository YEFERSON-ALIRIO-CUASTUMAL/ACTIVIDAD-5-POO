public class Habitacion {

    private int numero;
    private double precioDia;
    private Huesped huesped;

    public Habitacion(int numero, double precioDia) {
        this.numero = numero;
        this.precioDia = precioDia;
        this.huesped = null;
    }

    public int getNumero() {
        return numero;
    }

    public double getPrecioDia() {
        return precioDia;
    }

    public Huesped getHuesped() {
        return huesped;
    }

    public boolean estaDisponible() {
        return huesped == null;
    }

    public void ocupar(Huesped huesped) {

        if (!estaDisponible()) {
            throw new IllegalStateException("Habitacion ocupada");
        }

        this.huesped = huesped;
    }

    public void liberar() {
        huesped = null;
    }
}