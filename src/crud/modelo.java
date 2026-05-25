package crud;

import java.sql.*;

public class modelo {

    // Cambia estos datos si tu usuario, contraseña o nombre de BD son diferentes.
    private final String url = "jdbc:mariadb://localhost:3306/Tienda?useUnicode=true&characterEncoding=UTF-8";
    private final String usuario = "root";
    private final String password = "";

    public modelo() {
        crearTablas();
    }

    private Connection conectar() throws SQLException {
        return DriverManager.getConnection(url, usuario, password);
    }

    private void crearTablas() {
        String customers = """
            CREATE TABLE IF NOT EXISTS Customers(
                customer_id INT AUTO_INCREMENT PRIMARY KEY,
                customer_name VARCHAR(255) NOT NULL
            ) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci
        """;

        String orders = """
            CREATE TABLE IF NOT EXISTS `Orders`(
                order_id INT AUTO_INCREMENT PRIMARY KEY,
                customer_id INT NOT NULL,
                order_date DATE NOT NULL,
                CONSTRAINT fk_orders_customers
                    FOREIGN KEY(customer_id)
                    REFERENCES Customers(customer_id)
                    ON DELETE CASCADE
            ) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci
        """;

        String shipments = """
            CREATE TABLE IF NOT EXISTS Shipments(
                shipment_id INT AUTO_INCREMENT PRIMARY KEY,
                order_id INT NOT NULL,
                shipment_date DATE NOT NULL,
                CONSTRAINT fk_shipments_orders
                    FOREIGN KEY(order_id)
                    REFERENCES `Orders`(order_id)
                    ON DELETE CASCADE
            ) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci
        """;

        try (Connection conexion = conectar(); Statement sentencia = conexion.createStatement()) {
            sentencia.execute(customers);
            sentencia.execute(orders);
            sentencia.execute(shipments);
        } catch (SQLException e) {
            System.out.println("Error creando tablas: " + e.getMessage());
        }
    }

    public void insertarCustomer(String nombre) {
        ejecutar("INSERT INTO Customers(customer_name) VALUES(?)", nombre);
    }

    public void actualizarCustomer(int id, String nombre) {
        ejecutar("UPDATE Customers SET customer_name=? WHERE customer_id=?", nombre, id);
    }

    public void eliminarCustomer(int id) {
        ejecutar("DELETE FROM Customers WHERE customer_id=?", id);
    }

    public ResultSet listarCustomers() {
        return consultar("SELECT * FROM Customers");
    }

    public void insertarOrder(int customerId, String fecha) {
        ejecutar("INSERT INTO `Orders`(customer_id, order_date) VALUES(?, ?)", customerId, fecha);
    }

    public void actualizarOrder(int id, int customerId, String fecha) {
        ejecutar("UPDATE `Orders` SET customer_id=?, order_date=? WHERE order_id=?", customerId, fecha, id);
    }

    public void eliminarOrder(int id) {
        ejecutar("DELETE FROM `Orders` WHERE order_id=?", id);
    }

    public ResultSet listarOrders() {
        return consultar("SELECT * FROM `Orders`");
    }

    public void insertarShipment(int orderId, String fecha) {
        ejecutar("INSERT INTO Shipments(order_id, shipment_date) VALUES(?, ?)", orderId, fecha);
    }

    public void actualizarShipment(int id, int orderId, String fecha) {
        ejecutar("UPDATE Shipments SET order_id=?, shipment_date=? WHERE shipment_id=?", orderId, fecha, id);
    }

    public void eliminarShipment(int id) {
        ejecutar("DELETE FROM Shipments WHERE shipment_id=?", id);
    }

    public ResultSet listarShipments() {
        return consultar("SELECT * FROM Shipments");
    }

    private void ejecutar(String sql, Object... datos) {
        try (Connection conexion = conectar(); PreparedStatement sentencia = conexion.prepareStatement(sql)) {
            for (int i = 0; i < datos.length; i++) {
                sentencia.setObject(i + 1, datos[i]);
            }
            sentencia.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Error SQL: " + e.getMessage());
        }
    }

    private ResultSet consultar(String sql) {
        try {
            Connection conexion = conectar();
            PreparedStatement sentencia = conexion.prepareStatement(sql);
            return sentencia.executeQuery();
        } catch (SQLException e) {
            System.out.println("Error consultando: " + e.getMessage());
            return null;
        }
    }
}
