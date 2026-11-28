-- ============================================================
-- Proyecto "El Desvare" - Corte 3
-- Base de datos: eldesvare (MariaDB 10.3.7)
-- ATENCION: este script BORRA la base eldesvare si ya existe
-- y la crea de nuevo (8 tablas + registros de ejemplo).
-- ============================================================

DROP DATABASE IF EXISTS `eldesvare`;
CREATE DATABASE `eldesvare` DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci;
USE `eldesvare`;

-- ------------------------------------------------------------
-- Tabla: categoria
-- ------------------------------------------------------------
CREATE TABLE `categoria` (
  `idCategoria` int(11) NOT NULL AUTO_INCREMENT,
  `nombre` varchar(50) NOT NULL,
  PRIMARY KEY (`idCategoria`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

-- ------------------------------------------------------------
-- Tabla: proveedor
-- ------------------------------------------------------------
CREATE TABLE `proveedor` (
  `nit` int(15) NOT NULL,
  `nombre` varchar(100) NOT NULL,
  `ciudad` varchar(60) DEFAULT NULL,
  `direccion` varchar(100) DEFAULT NULL,
  `telefono` varchar(17) DEFAULT NULL,
  PRIMARY KEY (`nit`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

-- ------------------------------------------------------------
-- Tabla: cliente
-- ------------------------------------------------------------
CREATE TABLE `cliente` (
  `cedula` int(15) NOT NULL,
  `nombreCompleto` varchar(80) NOT NULL,
  `direccion` varchar(100) DEFAULT NULL,
  `telefono` varchar(17) DEFAULT NULL,
  `correo` varchar(100) DEFAULT NULL,
  PRIMARY KEY (`cedula`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

-- ------------------------------------------------------------
-- Tabla NUEVA: tipousuario (grupos de usuarios: Administrador, Vendedor)
-- ------------------------------------------------------------
CREATE TABLE `tipousuario` (
  `idTipoUsuario` int(11) NOT NULL AUTO_INCREMENT,
  `nombre` varchar(30) NOT NULL,
  PRIMARY KEY (`idTipoUsuario`),
  UNIQUE KEY `UQ_TIPOUSUARIO_NOMBRE` (`nombre`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

-- ------------------------------------------------------------
-- Tabla: usuario
-- clave guarda el hash BCrypt (60 caracteres), no texto plano
-- ------------------------------------------------------------
CREATE TABLE `usuario` (
  `idUsuario` int(11) NOT NULL AUTO_INCREMENT,
  `nombreUsuario` varchar(50) NOT NULL,
  `clave` varchar(100) NOT NULL,
  `correo` varchar(100) DEFAULT NULL,
  `idTipoUsuario` int(11) NOT NULL,
  PRIMARY KEY (`idUsuario`),
  UNIQUE KEY `UQ_USUARIO_NOMBRE` (`nombreUsuario`),
  KEY `FK_USUARIO_TIPO` (`idTipoUsuario`),
  CONSTRAINT `FK_USUARIO_TIPO` FOREIGN KEY (`idTipoUsuario`) REFERENCES `tipousuario` (`idTipoUsuario`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

-- ------------------------------------------------------------
-- Tabla: producto
-- ------------------------------------------------------------
CREATE TABLE `producto` (
  `codigo` int(11) NOT NULL,
  `nombre` varchar(100) NOT NULL,
  `idCategoria` int(11) NOT NULL,
  `nitProveedor` int(15) NOT NULL,
  `precioCompra` double NOT NULL,
  `iva` double NOT NULL,
  `precioVenta` double NOT NULL,
  `stock` int(11) NOT NULL,
  PRIMARY KEY (`codigo`),
  KEY `FK_PRODUCTO_CATEGORIA` (`idCategoria`),
  KEY `FK_PRODUCTO_PROVEEDOR` (`nitProveedor`),
  CONSTRAINT `FK_PRODUCTO_CATEGORIA` FOREIGN KEY (`idCategoria`) REFERENCES `categoria` (`idCategoria`),
  CONSTRAINT `FK_PRODUCTO_PROVEEDOR` FOREIGN KEY (`nitProveedor`) REFERENCES `proveedor` (`nit`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

-- ------------------------------------------------------------
-- Tabla: venta (id ahora es AUTO_INCREMENT)
-- ------------------------------------------------------------
CREATE TABLE `venta` (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `fecha` date NOT NULL,
  `cedulaCliente` int(15) NOT NULL,
  `idUsuario` int(11) NOT NULL,
  `valorVenta` double NOT NULL,
  `ivaVenta` double NOT NULL,
  `totalVenta` double NOT NULL,
  PRIMARY KEY (`id`),
  KEY `FK_VENTA_CLIENTE` (`cedulaCliente`),
  KEY `FK_VENTA_USUARIO` (`idUsuario`),
  CONSTRAINT `FK_VENTA_CLIENTE` FOREIGN KEY (`cedulaCliente`) REFERENCES `cliente` (`cedula`),
  CONSTRAINT `FK_VENTA_USUARIO` FOREIGN KEY (`idUsuario`) REFERENCES `usuario` (`idUsuario`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

-- ------------------------------------------------------------
-- Tabla: detalleventa (une venta con producto)
-- ------------------------------------------------------------
CREATE TABLE `detalleventa` (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `idVenta` int(11) NOT NULL,
  `codigoProducto` int(11) NOT NULL,
  `cantidad` int(11) NOT NULL,
  `valorVenta` double NOT NULL,
  `valorIva` double NOT NULL,
  `valorTotal` double NOT NULL,
  PRIMARY KEY (`id`),
  KEY `FK_DETALLE_VENTA` (`idVenta`),
  KEY `FK_DETALLE_PRODUCTO` (`codigoProducto`),
  CONSTRAINT `FK_DETALLE_VENTA` FOREIGN KEY (`idVenta`) REFERENCES `venta` (`id`),
  CONSTRAINT `FK_DETALLE_PRODUCTO` FOREIGN KEY (`codigoProducto`) REFERENCES `producto` (`codigo`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

-- ============================================================
-- REGISTROS DE EJEMPLO
-- ============================================================

INSERT INTO `categoria` (`idCategoria`, `nombre`) VALUES
	(1, 'Comida'),
	(2, 'Aseo'),
	(3, 'Cuidado Personal');

INSERT INTO `proveedor` (`nit`, `nombre`, `ciudad`, `direccion`, `telefono`) VALUES
	(900100200, 'Distribuidora La Esperanza', 'Bucaramanga', 'Carrera 15 # 30-20', '3001112233'),
	(900200300, 'Alimentos del Oriente', 'Floridablanca', 'Calle 5 # 12-40', '3002223344'),
	(900300400, 'Aseo Total', 'Bucaramanga', 'Calle 36 # 20-15', '3003334455'),
	(900400500, 'Cosmeticos y Mas', 'Giron', 'Carrera 25 # 8-30', '3004445566');

INSERT INTO `cliente` (`cedula`, `nombreCompleto`, `direccion`, `telefono`, `correo`) VALUES
	(1098100100, 'Carlos Andres Gomez Perez', 'Calle 20 # 15-30', '3101112233', 'cgomez@correo.com'),
	(1098200200, 'Maria Fernanda Rojas Diaz', 'Carrera 9 # 12-45', '3112223344', 'mrojas@correo.com'),
	(91500300, 'Luis Eduardo Martinez', 'Calle 45 # 22-10', '3123334455', 'lmartinez@correo.com'),
	(63400400, 'Ana Milena Torres', 'Carrera 27 # 33-18', '3134445566', 'atorres@correo.com'),
	(1005500500, 'Jorge Ivan Castillo', 'Calle 10 # 8-60', '3145556677', 'jcastillo@correo.com');

-- Grupos de usuarios
INSERT INTO `tipousuario` (`idTipoUsuario`, `nombre`) VALUES
	(1, 'Administrador'),
	(2, 'Vendedor');

-- Claves en BCrypt. Claves reales para probar el login:
--   admin     -> admin123
--   vendedor1 -> ven123
--   vendedor2 -> ven456
INSERT INTO `usuario` (`idUsuario`, `nombreUsuario`, `clave`, `correo`, `idTipoUsuario`) VALUES
	(1, 'admin', '$2a$10$KFOz2UvQiZorwKK6PcG/RecP/qNHNg16IeUg0KJxT1awrJnuoL41y', 'admin@eldesvare.com', 1),
	(2, 'vendedor1', '$2a$10$a17mgNukZvYhJ4JtmCRdGec52tkWkWrvQjfZVUAvHg.XYCxkVZCq2', 'vendedor1@eldesvare.com', 2),
	(3, 'vendedor2', '$2a$10$oDZpRhC97vH4o9jhA9pxdejwS7nUFKMz2AJS40r3VoUh7NNOf0f7e', 'vendedor2@eldesvare.com', 2);

-- Comida (categoria 1), Aseo (2), Cuidado Personal (3)
INSERT INTO `producto` (`codigo`, `nombre`, `idCategoria`, `nitProveedor`, `precioCompra`, `iva`, `precioVenta`, `stock`) VALUES
	(1, 'Arroz 500 g', 1, 900100200, 1500, 0, 2000, 80),
	(2, 'Leche 1 L', 1, 900200300, 3200, 0, 4000, 60),
	(3, 'Huevos docena', 1, 900200300, 6500, 0, 8000, 40),
	(4, 'Galletas de sal', 1, 900100200, 2200, 19, 3000, 50),
	(5, 'Detergente en polvo 1 kg', 2, 900300400, 7800, 19, 10000, 30),
	(6, 'Jabon de loza', 2, 900300400, 2700, 19, 3500, 35),
	(7, 'Cloro 1 L', 2, 900300400, 3000, 19, 4000, 25),
	(8, 'Papel higienico x4', 2, 900300400, 4600, 19, 6000, 45),
	(9, 'Jabon de bano', 3, 900400500, 1900, 19, 2500, 70),
	(10, 'Crema dental', 3, 900400500, 3800, 19, 5000, 40),
	(11, 'Champu 400 ml', 3, 900400500, 9000, 19, 12000, 20),
	(12, 'Desodorante', 3, 900400500, 6800, 19, 9000, 25);

-- valorVenta = suma sin IVA, ivaVenta = suma del IVA, totalVenta = valorVenta + ivaVenta
INSERT INTO `venta` (`id`, `fecha`, `cedulaCliente`, `idUsuario`, `valorVenta`, `ivaVenta`, `totalVenta`) VALUES
	(1, '2026-10-26', 1098100100, 2, 24000, 1900, 25900),
	(2, '2026-10-27', 1098200200, 3, 23000, 4370, 27370),
	(3, '2026-10-28', 91500300, 2, 32000, 3040, 35040),
	(4, '2026-10-30', 63400400, 3, 26000, 4940, 30940),
	(5, '2026-11-01', 1005500500, 2, 31000, 1710, 32710);

INSERT INTO `detalleventa` (`id`, `idVenta`, `codigoProducto`, `cantidad`, `valorVenta`, `valorIva`, `valorTotal`) VALUES
	(1, 1, 1, 3, 6000, 0, 6000),
	(2, 1, 2, 2, 8000, 0, 8000),
	(3, 1, 5, 1, 10000, 1900, 11900),
	(4, 2, 4, 2, 6000, 1140, 7140),
	(5, 2, 10, 1, 5000, 950, 5950),
	(6, 2, 11, 1, 12000, 2280, 14280),
	(7, 3, 3, 2, 16000, 0, 16000),
	(8, 3, 7, 1, 4000, 760, 4760),
	(9, 3, 8, 2, 12000, 2280, 14280),
	(10, 4, 9, 4, 10000, 1900, 11900),
	(11, 4, 12, 1, 9000, 1710, 10710),
	(12, 4, 6, 2, 7000, 1330, 8330),
	(13, 5, 1, 5, 10000, 0, 10000),
	(14, 5, 2, 3, 12000, 0, 12000),
	(15, 5, 4, 1, 3000, 570, 3570),
	(16, 5, 8, 1, 6000, 1140, 7140);
