package crud;

import java.sql.ResultSet;
import java.text.SimpleDateFormat;
import java.util.Date;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class controlador {

    private vistaprincipal vista;
    private modelo modelo;

    public controlador(vistaprincipal vista, modelo modelo) {
        this.vista = vista;
        this.modelo = modelo;
        iniciarEventos();
        cargarTablas();
    }

    private void iniciarEventos() {
        // Clientes
        vista.getInsertar().addActionListener(e -> insertarCustomer());
        vista.getActualizar().addActionListener(e -> actualizarCustomer());
        vista.getEliminar().addActionListener(e -> eliminarCustomer());

        // Pedidos
        vista.getInsertar2().addActionListener(e -> insertarOrder());
        vista.getActualizar2().addActionListener(e -> actualizarOrder());
        vista.getEliminar2().addActionListener(e -> eliminarOrder());

        // Cargamentos
        vista.getInsertar3().addActionListener(e -> insertarShipment());
        vista.getActualizar3().addActionListener(e -> actualizarShipment());
        vista.getEliminar3().addActionListener(e -> eliminarShipment());

        vista.getRegistrosClientes().addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent e) {
                int fila = vista.getRegistrosClientes().getSelectedRow();

                if (fila >= 0) {
                    vista.getcliente().setText(
                            vista.getRegistrosClientes().getValueAt(fila, 0).toString()
                    );

                    vista.getnombrecliente().setText(
                            vista.getRegistrosClientes().getValueAt(fila, 1).toString()
                    );
                }
            }
        });

        vista.getRegistrosPedidos().addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent e) {
                int fila = vista.getRegistrosPedidos().getSelectedRow();

                if (fila >= 0) {
                    vista.getpedido().setText(
                            vista.getRegistrosPedidos().getValueAt(fila, 0).toString()
                    );

                    vista.getcliente2().setText(
                            vista.getRegistrosPedidos().getValueAt(fila, 1).toString()
                    );

                    vista.getPedido().setValue(
                            java.sql.Date.valueOf(
                                    vista.getRegistrosPedidos().getValueAt(fila, 2).toString()
                            )
                    );
                }
            }
        });

        vista.getRegistrosCargamentos().addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent e) {
                int fila = vista.getRegistrosCargamentos().getSelectedRow();

                if (fila >= 0) {
                    vista.getcargamento().setText(
                            vista.getRegistrosCargamentos().getValueAt(fila, 0).toString()
                    );

                    vista.getpedido2().setText(
                            vista.getRegistrosCargamentos().getValueAt(fila, 1).toString()
                    );

                    vista.getEnvio().setValue(
                            java.sql.Date.valueOf(
                                    vista.getRegistrosCargamentos().getValueAt(fila, 2).toString()
                            )
                    );
                }
            }
        });
    }

    private String obtenerFechaPedido() {
        Date fecha = (Date) vista.getPedido().getValue();
        return new SimpleDateFormat("yyyy-MM-dd").format(fecha);
    }

    private String obtenerFechaEnvio() {
        Date fecha = (Date) vista.getEnvio().getValue();
        return new SimpleDateFormat("yyyy-MM-dd").format(fecha);
    }

    private void insertarCustomer() {
        modelo.insertarCustomer(vista.getnombrecliente().getText());
        cargarCustomers();
        limpiarCustomers();
    }

    private void actualizarCustomer() {
        modelo.actualizarCustomer(
                Integer.parseInt(vista.getcliente().getText()),
                vista.getnombrecliente().getText()
        );

        cargarCustomers();
        limpiarCustomers();
    }

    private void eliminarCustomer() {
        modelo.eliminarCustomer(
                Integer.parseInt(vista.getcliente().getText())
        );

        cargarTablas();
        limpiarCustomers();
    }

    private void insertarOrder() {
        modelo.insertarOrder(
                Integer.parseInt(vista.getcliente2().getText()),
                obtenerFechaPedido()
        );

        cargarOrders();
        limpiarOrders();
    }

    private void actualizarOrder() {
        modelo.actualizarOrder(
                Integer.parseInt(vista.getpedido().getText()),
                Integer.parseInt(vista.getcliente2().getText()),
                obtenerFechaPedido()
        );

        cargarOrders();
        limpiarOrders();
    }

    private void eliminarOrder() {
        modelo.eliminarOrder(
                Integer.parseInt(vista.getpedido().getText())
        );

        cargarTablas();
        limpiarOrders();
    }

    private void insertarShipment() {
        modelo.insertarShipment(
                Integer.parseInt(vista.getpedido2().getText()),
                obtenerFechaEnvio()
        );

        cargarShipments();
        limpiarShipments();
    }

    private void actualizarShipment() {
        modelo.actualizarShipment(
                Integer.parseInt(vista.getcargamento().getText()),
                Integer.parseInt(vista.getpedido2().getText()),
                obtenerFechaEnvio()
        );

        cargarShipments();
        limpiarShipments();
    }

    private void eliminarShipment() {
        modelo.eliminarShipment(
                Integer.parseInt(vista.getcargamento().getText())
        );

        cargarShipments();
        limpiarShipments();
    }

    private void cargarTablas() {
        cargarCustomers();
        cargarOrders();
        cargarShipments();
    }

    private void cargarCustomers() {
        DefaultTableModel tabla = new DefaultTableModel(
                new String[]{"ID", "Nombre Cliente"},
                0
        );

        try {
            ResultSet datos = modelo.listarCustomers();

            while (datos != null && datos.next()) {
                tabla.addRow(new Object[]{
                    datos.getInt("customer_id"),
                    datos.getString("customer_name")
                });
            }

            vista.getRegistrosClientes().setModel(tabla);

        } catch (Exception e) {
            JOptionPane.showMessageDialog(vista, "Error cargando clientes: " + e.getMessage());
        }
    }

    private void cargarOrders() {
        DefaultTableModel tabla = new DefaultTableModel(
                new String[]{"ID Pedido", "ID Cliente", "Fecha Pedido"},
                0
        );

        try {
            ResultSet datos = modelo.listarOrders();

            while (datos != null && datos.next()) {
                tabla.addRow(new Object[]{
                    datos.getInt("order_id"),
                    datos.getInt("customer_id"),
                    datos.getString("order_date")
                });
            }

            vista.getRegistrosPedidos().setModel(tabla);

        } catch (Exception e) {
            JOptionPane.showMessageDialog(vista, "Error cargando pedidos: " + e.getMessage());
        }
    }

    private void cargarShipments() {
        DefaultTableModel tabla = new DefaultTableModel(
                new String[]{"ID Cargamento", "ID Pedido", "Fecha Envío"},
                0
        );

        try {
            ResultSet datos = modelo.listarShipments();

            while (datos != null && datos.next()) {
                tabla.addRow(new Object[]{
                    datos.getInt("shipment_id"),
                    datos.getInt("order_id"),
                    datos.getString("shipment_date")
                });
            }

            vista.getRegistrosCargamentos().setModel(tabla);

        } catch (Exception e) {
            JOptionPane.showMessageDialog(vista, "Error cargando cargamentos: " + e.getMessage());
        }
    }

    private void limpiarCustomers() {
        vista.getcliente().setText("");
        vista.getnombrecliente().setText("");
    }

    private void limpiarOrders() {
        vista.getpedido().setText("");
        vista.getcliente2().setText("");
        vista.getPedido().setValue(new Date());
    }

    private void limpiarShipments() {
        vista.getcargamento().setText("");
        vista.getpedido2().setText("");
        vista.getEnvio().setValue(new Date());
    }
}
