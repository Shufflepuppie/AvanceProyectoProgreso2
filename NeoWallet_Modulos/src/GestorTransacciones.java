import javax.swing.*;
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

    public Transaccion agregarTransaccion(String descripcion, double monto, Categoria categoria, TipoTransaccion tipo) {

        Transaccion t = new Transaccion(descripcion, monto, categoria, tipo);

        //  Si es GASTO, verificar si hay saldo suficiente
        if (tipo == TipoTransaccion.GASTO) {

            double saldoActual = calcularSaldo(); // saldo antes de agregar el gasto

            if (monto > saldoActual) {
                JOptionPane.showMessageDialog(null,
                        "No se puede agregar el gasto porque supera el saldo actual.",
                        "Error",
                        JOptionPane.ERROR_MESSAGE);
                return null;
            }
        }

        // 2️⃣ Si es INGRESO o un GASTO válido, entonces se agrega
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
                if (t.getMonto() <= saldo ){
                    saldo -= t.getMonto();
                } else {
                    JOptionPane.showMessageDialog(null, "No se puede gastar mas del Saldo Actual.", "Información", JOptionPane.INFORMATION_MESSAGE);
                }

            }
        }
        return saldo;
    }

    public int getCantidadTransacciones() {
        return transacciones.size();
    }
}