import java.time.LocalDate;

public class Transaccion {

    private String descripcion;
    private double monto;
    private Categoria categoria;
    private TipoTransaccion tipo;
    private LocalDate fecha;

    public Transaccion(String descripcion, double monto,
                       Categoria categoria, TipoTransaccion tipo) {

        if (descripcion == null || descripcion.isBlank()) {
            throw new IllegalArgumentException("La descripción no puede estar vacía");
        }
        if (monto <= 0) {
            throw new IllegalArgumentException("El monto debe ser mayor a 0");
        }
        if (categoria == null) {
            throw new IllegalArgumentException("La categoría no puede ser nula");
        }
        if (tipo == null) {
            throw new IllegalArgumentException("El tipo no puede ser nulo");
        }

        this.descripcion = descripcion.trim();
        this.monto = monto;
        this.categoria = categoria;
        this.tipo = tipo;
        this.fecha = LocalDate.now();
    }

    public String getDescripcion() {
        return descripcion;
    }

    public double getMonto() {
        return monto;
    }

    public Categoria getCategoria() {
        return categoria;
    }

    public TipoTransaccion getTipo() {
        return tipo;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    @Override
    public String toString() {
        return "[" + fecha + "] " + tipo + " - " +
                categoria.getNombre() + " - $" + monto +
                " (" + descripcion + ")";
    }
}