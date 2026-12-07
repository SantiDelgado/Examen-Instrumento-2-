package ExamenSantiagoApolindar;

public class Empleado {
    private final String documento;
    private final String nombreCompleto;
    private final double sueldoMensual;
    private final int edad;
    private final String categoria;
    private final double aporteMensual;

    public Empleado(String documento, String nombreCompleto, double sueldoMensual, int edad, String categoria) {
        if (documento == null || documento.trim().length() == 0) {
            throw new IllegalArgumentException("El documento no puede estar vacío.");
        }
        if (!documento.trim().matches("[0-9]+")) {
            throw new IllegalArgumentException("El documento solo puede contener números.");
        }
        if (nombreCompleto == null || nombreCompleto.trim().length() == 0) {
            throw new IllegalArgumentException("El nombre no puede estar vacío.");
        }
        if (sueldoMensual <= 0 || Double.isNaN(sueldoMensual) || Double.isInfinite(sueldoMensual)) {
            throw new IllegalArgumentException("El sueldo debe ser mayor a cero.");
        }
        if (edad < 0) {
            throw new IllegalArgumentException("La edad no puede ser negativa.");
        }

        this.documento = documento.trim();
        this.nombreCompleto = nombreCompleto.trim();
        this.sueldoMensual = sueldoMensual;
        this.edad = edad;
        this.categoria = normalizarCategoria(categoria);
        this.aporteMensual = sueldoMensual * obtenerPorcentajeAporte(this.categoria);
    }

    private String normalizarCategoria(String categoria) {
        if (categoria == null || categoria.trim().length() == 0) {
            throw new IllegalArgumentException("La categoría no puede estar vacía.");
        }

        String categoriaLimpia = categoria.trim();
        return switch (categoriaLimpia.toLowerCase()) {
            case "basica", "básica" -> "Básica";
            case "plata" -> "Plata";
            case "oro" -> "Oro";
            case "platino" -> "Platino";
            default -> throw new IllegalArgumentException("La categoría indicada no es válida.");
        };
    }

    private double obtenerPorcentajeAporte(String categoria) {
        return switch (categoria) {
            case "Básica" -> 0.02;
            case "Plata" -> 0.04;
            case "Oro" -> 0.06;
            case "Platino" -> 0.08;
            default -> throw new IllegalStateException("Categoría no contemplada.");
        };
    }

    public String getDocumento() {
        return documento;
    }

    public int getEdad() {
        return edad;
    }

    @Override
    public String toString() {
        return "Documento: " + documento
                + "\nNombre completo: " + nombreCompleto
                + "\nSueldo mensual: " + sueldoMensual
                + "\nEdad: " + edad
                + "\nCategoría: " + categoria
                + "\nAporte mensual: " + aporteMensual;
    }
}