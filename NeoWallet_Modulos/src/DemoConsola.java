public class DemoConsola {

    public static void main(String[] args) {
        Categoria comida = new Categoria("Comida");
        Categoria transporte = new Categoria("Transporte");

        GestorTransacciones gestor = new GestorTransacciones();
        GestorPagosPendientes gestorPagos = new GestorPagosPendientes();

        // Transacciones normales
        gestor.agregarTransaccion("Almuerzo", 5.50, comida, TipoTransaccion.GASTO);
        gestor.agregarTransaccion("Sueldo", 500.0, transporte, TipoTransaccion.INGRESO);

        System.out.println("Transacciones:");
        for (Transaccion t : gestor.getTransacciones()) {
            System.out.println(" - " + t);
        }
        System.out.println("Saldo: " + gestor.calcularSaldo());

        // Cola de pagos
        gestorPagos.agregarPago("Pago Netflix", 10.0, comida);
        gestorPagos.agregarPago("Pago Spotify", 7.0, comida);

        System.out.println("\nPagos pendientes:");
        for (Transaccion p : gestorPagos.getPagosPendientes()) {
            System.out.println(" - " + p);
        }

        System.out.println("\nProcesando siguiente pago...");
        Transaccion procesado = gestorPagos.procesarSiguiente();
        System.out.println("Procesado: " + procesado);
        System.out.println("Pendientes ahora: " + gestorPagos.getCantidadPendientes());
    }
}
