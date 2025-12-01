import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class GestorPagosPendientes {

    private Queue<Transaccion> colaPagos;

    public GestorPagosPendientes() {
        this.colaPagos = new LinkedList<>();
    }

    //Agrega un pago a la cola como GASTO.
    public Transaccion agregarPago(String descripcion, double monto, Categoria categoria) {
        Transaccion pago = new Transaccion(descripcion, monto, categoria, TipoTransaccion.GASTO);
        colaPagos.add(pago);
        return pago;
    }

    /*
     Procesa (elimina y devuelve) el siguiente pago.
     @return el pago procesado, o null si la cola está vacía.
     */
    public Transaccion procesarSiguiente() {
        return colaPagos.poll(); // devuelve null si está vacío
    }

    //Consulta el siguiente pago sin eliminarlo.
    public Transaccion verSiguiente() {
        return colaPagos.peek();
    }

    public int getCantidadPendientes() {
        return colaPagos.size();
    }

    //Devuelve una lista copia de los pagos en la cola (para mostrar en la GUI).
    public List<Transaccion> getPagosPendientes() {
        return new ArrayList<>(colaPagos);
    }
}