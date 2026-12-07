package ExamenSantiagoApolindar;

import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;

public class Logica {
    private static final String[] CATEGORIAS = {"Básica", "Plata", "Oro", "Platino"};
    private static final String[] OPCIONES_MENU = {
            "Registrar empleado", "Mostrar empleados",
            "Consultar por documento", "Conteo por edades", "Salir"
    };
    private final List<Empleado> empleados = new ArrayList<>();

    public void iniciarPrograma() {
        while (true) {
            String opcion = (String) JOptionPane.showInputDialog(
                    null,
                    "Seleccione una opción:",
                    "Sistema de aportes",
                    JOptionPane.QUESTION_MESSAGE,
                    null,
                    OPCIONES_MENU,
                    OPCIONES_MENU[0]
            );
            if (opcion == null) {
                JOptionPane.showMessageDialog(null, "Programa finalizado.");
                return;
            }

            switch (opcion) {
                case "Registrar empleado" -> registrarEmpleadoDesdeVentana();
                case "Mostrar empleados" -> mostrarEmpleados();
                case "Consultar por documento" -> consultarEmpleado();
                case "Conteo por edades" -> mostrarConteoPorEdad();
                case "Salir" -> {
                    JOptionPane.showMessageDialog(null, "Programa finalizado.");
                    return;
                }
                default -> JOptionPane.showMessageDialog(null, "Opción no válida.");
            }
        }
    }

    private void registrarEmpleadoDesdeVentana() {
        String documento = solicitarDocumento();
        if (documento == null) {
            return;
        }

        String nombre = solicitarDatos("Nombre completo:");
        if (nombre == null) {
            return;
        }

        double sueldo = solicitarSueldo();
        if (sueldo < 0) {
            return;
        }

        int edad = solicitarEdad();
        if (edad < 0) {
            return;
        }

        String categoria = (String) JOptionPane.showInputDialog(
                null,
                "Seleccione la categoría de afiliación:",
                "Categoría",
                JOptionPane.QUESTION_MESSAGE,
                null,
                CATEGORIAS,
                CATEGORIAS[0]
        );
        if (categoria == null) {
            return;
        }

        try {
            Empleado empleado = new Empleado(documento, nombre, sueldo, edad, categoria);
            if (registrarEmpleado(empleado)) {
                JOptionPane.showMessageDialog(null, "Empleado registrado correctamente.");
            } else {
                JOptionPane.showMessageDialog(null, "Ya existe un empleado con ese documento.",
                        "Documento duplicado", JOptionPane.WARNING_MESSAGE);
            }
        } catch (IllegalArgumentException e) {
            JOptionPane.showMessageDialog(null, e.getMessage(),
                    "Datos no válidos", JOptionPane.WARNING_MESSAGE);
        }
    }

    private String solicitarDatos(String mensaje) {
        while (true) {
            String entrada = JOptionPane.showInputDialog(null, mensaje);
            if (entrada == null) {
                return null;
            }
            String texto = entrada.trim();
            if (texto.length() > 0) {
                return texto;
            }
            JOptionPane.showMessageDialog(null, "Este campo es obligatorio.",
                    "Dato requerido", JOptionPane.WARNING_MESSAGE);
        }
    }

    private String solicitarDocumento() {
        while (true) {
            String documento = solicitarDatos("Número de documento:");
            if (documento == null) {
                return null;
            }
            if (documento.matches("[0-9]+")) {
                return documento;
            }
            JOptionPane.showMessageDialog(null, "El documento solo puede contener números.",
                    "Dato no válido", JOptionPane.WARNING_MESSAGE);
        }
    }

    private double solicitarSueldo() {
        while (true) {
            String entrada = JOptionPane.showInputDialog(null, "Sueldo mensual:");
            if (entrada == null) {
                return -1;
            }
            try {
                double sueldo = Double.parseDouble(entrada.trim().replace(',', '.'));
                if (sueldo > 0 && !Double.isInfinite(sueldo)) {
                    return sueldo;
                }
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "Ingrese un valor numérico.",
                        "Dato no válido", JOptionPane.WARNING_MESSAGE);
                continue;
            }
            JOptionPane.showMessageDialog(null, "Ingrese un sueldo válido mayor a cero.",
                    "Dato no válido", JOptionPane.WARNING_MESSAGE);
        }
    }

    private int solicitarEdad() {
        while (true) {
            String entrada = JOptionPane.showInputDialog(null, "Edad:");
            if (entrada == null) {
                return -1;
            }
            try {
                int edad = Integer.parseInt(entrada.trim());
                if (edad >= 0) {
                    return edad;
                }
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "Ingrese una edad entera.",
                        "Dato no válido", JOptionPane.WARNING_MESSAGE);
                continue;
            }
            JOptionPane.showMessageDialog(null, "Ingrese una edad entera mayor o igual a cero.",
                    "Dato no válido", JOptionPane.WARNING_MESSAGE);
        }
    }

    private void mostrarEmpleados() {
        if (empleados.isEmpty()) {
            JOptionPane.showMessageDialog(null, "No hay empleados registrados.");
            return;
        }

        String listado = "EMPLEADOS REGISTRADOS\n\n";
        for (Empleado empleado : empleados) {
            listado += empleado + "\n\n";
        }
        JOptionPane.showMessageDialog(null, listado);
    }

    private void consultarEmpleado() {
        String documento = solicitarDatos("Ingrese el número de documento:");
        if (documento == null) {
            return;
        }

        Empleado empleado = buscarEmpleado(documento);
        if (empleado == null) {
            JOptionPane.showMessageDialog(null, "Empleado no encontrado.");
        } else {
            JOptionPane.showMessageDialog(null, empleado, "Empleado encontrado",
                    JOptionPane.INFORMATION_MESSAGE);
        }
    }

    private void mostrarConteoPorEdad() {
        JOptionPane.showMessageDialog(
                null,
                "Empleados mayores de 60 años: " + contarEmpleadosMayoresDe60()
                        + "\nEmpleados menores de 30 años: " + contarEmpleadosMenoresDe30(),
                "Conteo por edades",
                JOptionPane.INFORMATION_MESSAGE
        );
    }

    public boolean registrarEmpleado(Empleado empleado) {
        if (empleado == null) {
            throw new IllegalArgumentException("El empleado no puede ser nulo.");
        }
        if (buscarEmpleado(empleado.getDocumento()) != null) {
            return false;
        }
        empleados.add(empleado);
        return true;
    }

    public Empleado buscarEmpleado(String documento) {
        if (documento == null || documento.trim().length() == 0) {
            return null;
        }

        for (Empleado empleado : empleados) {
            if (empleado.getDocumento().equalsIgnoreCase(documento.trim())) {
                return empleado;
            }
        }
        return null;
    }

    public int contarEmpleadosMayoresDe60() {
        int cantidad = 0;
        for (Empleado empleado : empleados) {
            if (empleado.getEdad() > 60) {
                cantidad++;
            }
        }
        return cantidad;
    }

    public int contarEmpleadosMenoresDe30() {
        int cantidad = 0;
        for (Empleado empleado : empleados) {
            if (empleado.getEdad() < 30) {
                cantidad++;
            }
        }
        return cantidad;
    }
}