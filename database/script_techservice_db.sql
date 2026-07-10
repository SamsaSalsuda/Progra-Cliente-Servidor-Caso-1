CREATE DATABASE IF NOT EXISTS techservice_db;
USE techservice_db;

CREATE TABLE IF NOT EXISTS equipo (
    codigo VARCHAR(10) NOT NULL PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL,
    marca VARCHAR(50) NOT NULL,
    numero_serie VARCHAR(50) NOT NULL UNIQUE,
    estado VARCHAR(20) NOT NULL
);

INSERT INTO equipo (codigo, nombre, marca, numero_serie, estado) VALUES
('EQ001', 'Laptop Latitude 5420', 'Dell', 'SN-DL5420-001', 'Activo'),
('EQ002', 'Monitor 24 pulgadas', 'LG', 'SN-LG24-002', 'En reparacion'),
('EQ003', 'Impresora LaserJet Pro', 'HP', 'SN-HPLJ-003', 'Inactivo');
