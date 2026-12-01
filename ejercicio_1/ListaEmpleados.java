import java.util.ArrayList;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class ListaEmpleados {

    private ArrayList<Empleado> empleados;

    public ListaEmpleados() {
        empleados = new ArrayList<>();
    }

    public void agregarEmpleado(Empleado empleado) {
        empleados.add(empleado);
    }

    public ArrayList<Empleado> getEmpleados() {
        return empleados;
    }

    public double calcularNomina() {
        double total = 0;

        for (Empleado empleado : empleados) {
            total += empleado.calcularSalario();
        }

        return total;
    }

    public void guardarArchivo(File carpeta)
            throws IOException {

        File archivo = new File(carpeta, "Nómina.txt");

        try (FileWriter escritor = new FileWriter(archivo)) {

            escritor.write("NOMINA DE EMPLEADOS\n\n");

            for (Empleado empleado : empleados) {
                escritor.write(empleado.obtenerDatos());
                escritor.write("\n--------------------\n");
            }

            escritor.write("\nTotal nomina: "
                    + calcularNomina());
        }
    }
}