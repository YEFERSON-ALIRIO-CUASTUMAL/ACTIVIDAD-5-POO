public class Empleado {

    private String nombre;
    private String apellidos;
    private String cargo;
    private String genero;
    private double salarioDia;
    private int diasTrabajados;
    private double otrosIngresos;
    private double salud;
    private double pension;

    public Empleado(String nombre, String apellidos,
                    String cargo, String genero,
                    double salarioDia, int diasTrabajados,
                    double otrosIngresos, double salud,
                    double pension) {

        this.nombre = nombre;
        this.apellidos = apellidos;
        this.cargo = cargo;
        this.genero = genero;
        this.salarioDia = salarioDia;
        this.diasTrabajados = diasTrabajados;
        this.otrosIngresos = otrosIngresos;
        this.salud = salud;
        this.pension = pension;
    }

    public String getNombre() {
        return nombre;
    }

    public String getApellidos() {
        return apellidos;
    }

    public double calcularSalario() {
        return salarioDia * diasTrabajados
                + otrosIngresos - salud - pension;
    }

    public String obtenerDatos() {
        return "Nombre: " + nombre
                + "\nApellidos: " + apellidos
                + "\nCargo: " + cargo
                + "\nGenero: " + genero
                + "\nSalario diario: " + salarioDia
                + "\nDias trabajados: " + diasTrabajados
                + "\nOtros ingresos: " + otrosIngresos
                + "\nSalud: " + salud
                + "\nPension: " + pension
                + "\nSalario mensual: " + calcularSalario();
    }
}