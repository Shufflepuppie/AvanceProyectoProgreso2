import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Stack;

public class GestorTransacciones {

    private List<Transaccion> transacciones;
    private Stack<Transaccion> pilaHistorial;

    public GestorTransacciones() {
        this.transacciones = new ArrayList<>();
        this.pilaHistorial = new Stack<>();
    }

    public Transaccion agregarTransaccion(String descripcion, double monto,
                                          Categoria categoria, TipoTransaccion tipo) {

        Transaccion t = new Transaccion(descripcion, monto, categoria, tipo);
        transacciones.add(t);
        pilaHistorial.push(t);
        return t;
    }

    public Transaccion deshacerUltima() {
        if (pilaHistorial.isEmpty()) {
            return null;
        }
        Transaccion ultima = pilaHistorial.pop();
        transacciones.remove(ultima);
        return ultima;
    }

    public List<Transaccion> getTransacciones() {
        return Collections.unmodifiableList(transacciones);
    }

    public double calcularSaldo() {
        double saldo = 0.0;
        for (Transaccion t : transacciones) {
            if (t.getTipo() == TipoTransaccion.INGRESO) {
                saldo += t.getMonto();
            } else if (t.getTipo() == TipoTransaccion.GASTO) {
                saldo -= t.getMonto();
            }
        }
        return saldo;
    }

    public int getCantidadTransacciones() {
        return transacciones.size();
    }
}