import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Ventana {
    private JTabbedPane PannelPagos;
    private JPanel panel1;
    private JTextField txtDescTrans;
    private JTextField txtMontoTrans;
    private JComboBox cboCategoriaTrans;
    private JComboBox cboTipoTrans;
    private JButton btnAgregarTrans;
    private JButton btnDeshacer;
    private JTextArea txtTransList;
    private JButton btnAgregarPago;
    private JButton btnProcesar;
    private JTextArea txtPagosList;
    private JTextField txtDescPago;
    private JTextField txtMontoPago;
    private JComboBox cboCategoriaPago;
    private GestorTransacciones gestor = new GestorTransacciones();
    private GestorPagosPendientes gestorPagos = new GestorPagosPendientes();

    public Ventana() {
        inicializarCombos();
        inicializarCombosPagos();

        btnAgregarTrans.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    String descripcion = txtDescTrans.getText().trim();
                    String montoTexto = txtMontoTrans.getText().trim();

                    if (descripcion.isEmpty() || montoTexto.isEmpty()) {
                        JOptionPane.showMessageDialog(null, "Complete la descripción y el monto.", "Error", JOptionPane.ERROR_MESSAGE);
                        return;
                    }
                    double monto = Double.parseDouble(montoTexto);
                    Categoria categoria = (Categoria) cboCategoriaTrans.getSelectedItem();
                    TipoTransaccion tipo = (TipoTransaccion) cboTipoTrans.getSelectedItem();

                    if (categoria == null || tipo == null) {
                        JOptionPane.showMessageDialog(null, "Seleccione categoría y tipo.", "Error", JOptionPane.ERROR_MESSAGE);
                        return;
                    }
                    Transaccion t = gestor.agregarTransaccion(descripcion, monto, categoria, tipo);

                    if (t == null) {
                        return;
                    }
                    txtDescTrans.setText("");
                    txtMontoTrans.setText("");
                    if (cboCategoriaTrans.getItemCount() > 0) {
                        cboCategoriaTrans.setSelectedIndex(0);
                    }
                    if (cboTipoTrans.getItemCount() > 0) {
                        cboTipoTrans.setSelectedIndex(0);
                    }
                    StringBuilder sb = new StringBuilder();

                    sb.append("Listado de transacciones:\n\n");
                    for (Transaccion tr : gestor.getTransacciones()) {
                        sb.append(" - ").append(tr.toString()).append("\n");
                    }
                    sb.append("\nSaldo actual: $").append(gestor.calcularSaldo());
                    txtTransList.setText(sb.toString());
                    JOptionPane.showMessageDialog(null, "Transacción agregada.", "Información", JOptionPane.INFORMATION_MESSAGE);
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(null, "El monto debe ser un número válido.", "Error", JOptionPane.ERROR_MESSAGE);
                } catch (IllegalArgumentException ex) {
                    JOptionPane.showMessageDialog(null, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });
        btnDeshacer.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                Transaccion t = gestor.deshacerUltima();

                if (t == null) {
                    JOptionPane.showMessageDialog(null,
                            "No hay transacciones para deshacer.",
                            "Información",
                            JOptionPane.INFORMATION_MESSAGE);
                } else {
                    StringBuilder sb = new StringBuilder();
                    sb.append("Listado de transacciones:\n\n");
                    for (Transaccion tr : gestor.getTransacciones()) {
                        sb.append(" - ").append(tr.toString()).append("\n");
                    }
                    sb.append("\nSaldo actual: $").append(gestor.calcularSaldo());
                    txtTransList.setText(sb.toString());

                    JOptionPane.showMessageDialog(null, "Se deshizo la transacción:\n" + t, "Deshacer", JOptionPane.INFORMATION_MESSAGE);
                }
            }
        });
        btnAgregarPago.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    String descripcion = txtDescPago.getText().trim();
                    String montoTexto = txtMontoPago.getText().trim();
                    if (descripcion.isEmpty() || montoTexto.isEmpty()) {
                        JOptionPane.showMessageDialog(null, "Complete la descripción y el monto.", "Error", JOptionPane.ERROR_MESSAGE);
                        return;
                    }
                    double monto = Double.parseDouble(montoTexto);
                    Categoria categoria = (Categoria) cboCategoriaPago.getSelectedItem();
                    if (categoria == null) {
                        JOptionPane.showMessageDialog(null, "Seleccione una categoría.", "Error", JOptionPane.ERROR_MESSAGE);
                        return;
                    }
                    gestorPagos.agregarPago(descripcion, monto, categoria);
                    actualizarListaPagos();
                    txtDescPago.setText("");
                    txtMontoPago.setText("");
                    if (cboCategoriaPago.getItemCount() > 0) {
                        cboCategoriaPago.setSelectedIndex(0);
                    }
                    JOptionPane.showMessageDialog(null, "Pago pendiente agregado.", "Información", JOptionPane.INFORMATION_MESSAGE);
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(null, "El monto debe ser un número válido.", "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });
        btnProcesar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                Transaccion procesado = gestorPagos.procesarSiguiente();

                if (procesado == null) {
                    JOptionPane.showMessageDialog(null, "No hay pagos pendientes.", "Información", JOptionPane.INFORMATION_MESSAGE);
                } else {
                    // Actualizar la lista de la cola
                    actualizarListaPagos();

                    JOptionPane.showMessageDialog(null, "Pago procesado:\n" + procesado, "Procesado", JOptionPane.INFORMATION_MESSAGE);
                }
            }
        });
    }
    private void inicializarCombos() {
        cboCategoriaTrans.removeAllItems();
        cboCategoriaTrans.addItem(new Categoria("Comida"));
        cboCategoriaTrans.addItem(new Categoria("Transporte"));
        cboCategoriaTrans.addItem(new Categoria("Estudios"));
        cboCategoriaTrans.addItem(new Categoria("Entretenimiento"));
        cboTipoTrans.removeAllItems();
        cboTipoTrans.addItem(TipoTransaccion.INGRESO);
        cboTipoTrans.addItem(TipoTransaccion.GASTO);
    }

    private void inicializarCombosPagos() {
        cboCategoriaPago.removeAllItems();

        cboCategoriaPago.addItem(new Categoria("Comida"));
        cboCategoriaPago.addItem(new Categoria("Servicios"));
        cboCategoriaPago.addItem(new Categoria("Streaming"));
        cboCategoriaPago.addItem(new Categoria("Suscripciones"));

        txtPagosList.setEditable(false);
    }

    private void actualizarListaPagos() {
        StringBuilder sb = new StringBuilder();
        sb.append("Pagos pendientes en cola:\n\n");
        for (Transaccion t : gestorPagos.getPagosPendientes()) {
            sb.append(" - ").append(t).append("\n");
        }
        sb.append("\nTotal pendientes: ").append(gestorPagos.getCantidadPendientes());
        txtPagosList.setText(sb.toString());
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("NeoWallet Demo");
        frame.setContentPane(new Ventana().panel1);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.pack();
        frame.setVisible(true);
    }
}

