-- Conversión de Tienda.db (SQLite) a MariaDB/MySQL
-- Base de datos original: Tienda.db
-- Tablas: Customers, Orders, Shipments

CREATE DATABASE IF NOT EXISTS `tienda`
  DEFAULT CHARACTER SET utf8mb4
  DEFAULT COLLATE utf8mb4_general_ci;

USE `tienda`;

SET FOREIGN_KEY_CHECKS = 0;

DROP TABLE IF EXISTS `Shipments`;
DROP TABLE IF EXISTS `Orders`;
DROP TABLE IF EXISTS `Customers`;

SET FOREIGN_KEY_CHECKS = 1;

CREATE TABLE `Customers` (
  `customer_id` INT NOT NULL AUTO_INCREMENT,
  `customer_name` VARCHAR(255) NOT NULL,
  PRIMARY KEY (`customer_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci AUTO_INCREMENT=3;

CREATE TABLE `Orders` (
  `order_id` INT NOT NULL AUTO_INCREMENT,
  `customer_id` INT NOT NULL,
  `order_date` DATE NOT NULL,
  PRIMARY KEY (`order_id`),
  KEY `idx_orders_customer_id` (`customer_id`),
  CONSTRAINT `fk_orders_customers`
    FOREIGN KEY (`customer_id`)
    REFERENCES `Customers` (`customer_id`)
    ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci AUTO_INCREMENT=2;

CREATE TABLE `Shipments` (
  `shipment_id` INT NOT NULL AUTO_INCREMENT,
  `order_id` INT NOT NULL,
  `shipment_date` DATE NOT NULL,
  PRIMARY KEY (`shipment_id`),
  KEY `idx_shipments_order_id` (`order_id`),
  CONSTRAINT `fk_shipments_orders`
    FOREIGN KEY (`order_id`)
    REFERENCES `Orders` (`order_id`)
    ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci AUTO_INCREMENT=2;

-- La base SQLite no contiene registros en Customers, Orders ni Shipments.
-- Solo existían valores internos de AUTOINCREMENT: Customers=2, Orders=1, Shipments=1.
