-- MySQL dump 10.13  Distrib 8.0.44, for Win64 (x86_64)
--
-- Host: localhost    Database: personal
-- ------------------------------------------------------
-- Server version	8.0.44

/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!50503 SET NAMES utf8 */;
/*!40103 SET @OLD_TIME_ZONE=@@TIME_ZONE */;
/*!40103 SET TIME_ZONE='+00:00' */;
/*!40014 SET @OLD_UNIQUE_CHECKS=@@UNIQUE_CHECKS, UNIQUE_CHECKS=0 */;
/*!40014 SET @OLD_FOREIGN_KEY_CHECKS=@@FOREIGN_KEY_CHECKS, FOREIGN_KEY_CHECKS=0 */;
/*!40101 SET @OLD_SQL_MODE=@@SQL_MODE, SQL_MODE='NO_AUTO_VALUE_ON_ZERO' */;
/*!40111 SET @OLD_SQL_NOTES=@@SQL_NOTES, SQL_NOTES=0 */;

--
-- Table structure for table `categoria`
--

DROP TABLE IF EXISTS `categoria`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `categoria` (
  `id_categoria` bigint NOT NULL AUTO_INCREMENT,
  `codigo` varchar(255) DEFAULT NULL,
  `descripcion` varchar(255) DEFAULT NULL,
  `tipo_liquidacion` varchar(255) DEFAULT NULL,
  `sueldo` decimal(10,2) DEFAULT NULL,
  `estado` tinyint NOT NULL DEFAULT '1',
  PRIMARY KEY (`id_categoria`)
) ENGINE=InnoDB AUTO_INCREMENT=13 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `categoria`
--

LOCK TABLES `categoria` WRITE;
/*!40000 ALTER TABLE `categoria` DISABLE KEYS */;
INSERT INTO `categoria` VALUES (2,'OFM','Oficial Multiple','Quincenal',1700000.00,0),(3,'OFM','Oficial Multiple ','Quincenal',1200000.00,0),(4,'ING','Ingresante','Quincenal',800000.00,1),(6,'OPM','Operario Multiple',NULL,1300000.00,1),(11,'PL','Personale de Limpieza',NULL,750000.00,1),(12,'PAD','Personal Administrativo',NULL,1400000.00,1);
/*!40000 ALTER TABLE `categoria` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `employees`
--

DROP TABLE IF EXISTS `employees`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `employees` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `apellido` varchar(255) DEFAULT NULL,
  `dni` varchar(255) DEFAULT NULL,
  `email` varchar(255) DEFAULT NULL,
  `estado` bit(1) NOT NULL,
  `fechaingreso` date DEFAULT NULL,
  `nombre` varchar(255) DEFAULT NULL,
  `telefono` varchar(255) DEFAULT NULL,
  `categoria` bigint DEFAULT NULL,
  PRIMARY KEY (`id`),
  KEY `FK2u7q2q29xhvbfmh8cjb8h4kt1` (`categoria`),
  CONSTRAINT `FK2u7q2q29xhvbfmh8cjb8h4kt1` FOREIGN KEY (`categoria`) REFERENCES `categoria` (`id_categoria`)
) ENGINE=InnoDB AUTO_INCREMENT=17 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `employees`
--

LOCK TABLES `employees` WRITE;
/*!40000 ALTER TABLE `employees` DISABLE KEYS */;
INSERT INTO `employees` VALUES (3,'Diaz','10349128','ramirogarcia11111@gmail.com',_binary '','2026-01-28','Jose Noel','1167254429',2),(13,'Duarte','45228260','nicoleduarte830@gmail.com',_binary '','2026-02-08','Erica Luciana','1198264759',2);
/*!40000 ALTER TABLE `employees` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `refresh_token`
--

DROP TABLE IF EXISTS `refresh_token`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `refresh_token` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `token` varchar(500) NOT NULL,
  `usuario_id` bigint NOT NULL,
  `fecha_expiracion` datetime NOT NULL,
  `revocado` tinyint NOT NULL,
  PRIMARY KEY (`id`),
  UNIQUE KEY `token` (`token`),
  KEY `fk_refresh_token_usuario` (`usuario_id`),
  CONSTRAINT `fk_refresh_token_usuario` FOREIGN KEY (`usuario_id`) REFERENCES `usuario` (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=39 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `refresh_token`
--

LOCK TABLES `refresh_token` WRITE;
/*!40000 ALTER TABLE `refresh_token` DISABLE KEYS */;
INSERT INTO `refresh_token` VALUES (25,'eyJhbGciOiJIUzI1NiJ9.eyJuYW1lIjoibmljb2xlIiwiZW1haWwiOiJuaWNvbGVkdWFydGUyMDAzQGdtYWlsLmNvbSIsInN1YiI6Im5pY29sZSIsImlhdCI6MTc5MTA1NTE3NSwiZXhwIjoxNzkxNjU5OTc1fQ.-Sx43r4RRgb-pkRU6lnjdV6CHxDTVFqG43r9f2OInW8',15,'3176-09-04 16:19:35',0),(26,'eyJhbGciOiJIUzI1NiJ9.eyJuYW1lIjoibmljb2xlIiwiZW1haWwiOiJuaWNvbGVkdWFydGUyMDAzQGdtYWlsLmNvbSIsInN1YiI6Im5pY29sZSIsImlhdCI6MTc5MTA2NTkzNCwiZXhwIjoxNzkxNjcwNzM0fQ.dzPSHc3CaYgcNcZ7ZLucwR0bISbNAs3YtbNGznjp_7c',15,'3176-09-04 19:18:54',1),(29,'eyJhbGciOiJIUzI1NiJ9.eyJuYW1lIjoibmljb2xlIiwiZW1haWwiOiJuaWNvbGVkdWFydGUyMDAzQGdtYWlsLmNvbSIsInN1YiI6Im5pY29sZSIsImlhdCI6MTc5MTA2NjIzOSwiZXhwIjoxNzkxNjcxMDM5fQ.r4u-NOXqy6URC5cGHG2XqT_QmHkM8EFtOHc9bFhld8Q',15,'3176-09-04 19:23:59',1),(30,'eyJhbGciOiJIUzI1NiJ9.eyJuYW1lIjoiVGlnMjAyNiIsImVtYWlsIjoibmljb2xhc2FndXN0aW5nYXJjaWE0NkBnbWFpbC5jb20iLCJzdWIiOiJUaWcyMDI2IiwiaWF0IjoxNzkxMDY2MzExLCJleHAiOjE3OTE2NzExMTF9.OVgnfIin2njVNSzqFyZIhWgUOVyLWipIVSSXYTLCN34',23,'3176-09-04 19:25:12',0),(31,'eyJhbGciOiJIUzI1NiJ9.eyJuYW1lIjoibmljb2xlIiwiZW1haWwiOiJuaWNvbGVkdWFydGUyMDAzQGdtYWlsLmNvbSIsInN1YiI6Im5pY29sZSIsImlhdCI6MTc5MTA2NjM0MSwiZXhwIjoxNzkxNjcxMTQxfQ.hl10DJkEax_hc0lBbo2tBXxk-rsuZTVUi4WCMTM3EwY',15,'3176-09-04 19:25:41',1),(32,'eyJhbGciOiJIUzI1NiJ9.eyJlbWFpbCI6Im5pY29sZWR1YXJ0ZTIwMDNAZ21haWwuY29tIiwibmFtZSI6Im5pY29sZSIsInN1YiI6Im5pY29sZSIsImlhdCI6MTc5MTA2NzEwMCwiZXhwIjoxNzkxNjcxOTAwfQ._qE1O0B3-AN2P2iw4CFMj-wDVOEtlzyjAijTvP99ONc',15,'3176-09-04 19:38:21',0),(33,'eyJhbGciOiJIUzI1NiJ9.eyJuYW1lIjoibmljb2xlIiwiZW1haWwiOiJuaWNvbGVkdWFydGUyMDAzQGdtYWlsLmNvbSIsInN1YiI6Im5pY29sZSIsImlhdCI6MTc5MTEzOTAyOSwiZXhwIjoxNzkxNzQzODI5fQ.pySTkgSg2mF1X-61_JwZZYhhCTqIXNhLtfMZBysGF9s',15,'3176-09-05 15:37:10',0),(34,'eyJhbGciOiJIUzI1NiJ9.eyJlbWFpbCI6Im5pY29sZWR1YXJ0ZTIwMDNAZ21haWwuY29tIiwibmFtZSI6Im5pY29sZSIsInN1YiI6Im5pY29sZSIsImlhdCI6MTc5MTE1MDA3MiwiZXhwIjoxNzkxNzU0ODcyfQ.hzGb1PNldoEvkFQzeUvJ7RgA6rWLsj762eiXTEi1jvk',15,'3176-09-05 18:41:12',0),(35,'eyJhbGciOiJIUzI1NiJ9.eyJuYW1lIjoibmljb2xlIiwiZW1haWwiOiJuaWNvbGVkdWFydGUyMDAzQGdtYWlsLmNvbSIsInN1YiI6Im5pY29sZSIsImlhdCI6MTc5MTcyNjI3NywiZXhwIjoxNzkyMzMxMDc3fQ.qttpues_3G9akUOuEiEzHzF4OGSNcdIEtXUBXeMRRWU',15,'3176-09-12 10:44:38',0),(36,'eyJhbGciOiJIUzI1NiJ9.eyJlbWFpbCI6Im5pY29sZWR1YXJ0ZTIwMDNAZ21haWwuY29tIiwibmFtZSI6Im5pY29sZSIsInN1YiI6Im5pY29sZSIsImlhdCI6MTc5MTc1MTU5MywiZXhwIjoxNzkyMzU2MzkzfQ.O7J0CIy6IdD9XjcBT8iUDDxGiOLc2qsCffHkn3qogG4',15,'3176-09-12 17:46:33',0),(37,'eyJhbGciOiJIUzI1NiJ9.eyJlbWFpbCI6Im5pY29sZWR1YXJ0ZTIwMDNAZ21haWwuY29tIiwibmFtZSI6Im5pY29sZSIsInN1YiI6Im5pY29sZSIsImlhdCI6MTc5MTg0NTM4OSwiZXhwIjoxNzkyNDUwMTg5fQ.5Ofps877L8HJUnl_aEnoT496ItRzYd7pyNKqFDVt_8k',15,'3176-09-13 19:49:50',0),(38,'eyJhbGciOiJIUzI1NiJ9.eyJlbWFpbCI6Im5pY29sZWR1YXJ0ZTIwMDNAZ21haWwuY29tIiwibmFtZSI6Im5pY29sZSIsInN1YiI6Im5pY29sZSIsImlhdCI6MTc5MjM3Mjg2MCwiZXhwIjoxNzkyOTc3NjYwfQ.iLZOIZtwSBJADFH3TFdPrPY8yP47C3BfJfHJE8iy7yg',15,'3176-09-19 22:21:00',0);
/*!40000 ALTER TABLE `refresh_token` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `usuario`
--

DROP TABLE IF EXISTS `usuario`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `usuario` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `nombre` varchar(255) NOT NULL,
  `apellido` varchar(255) NOT NULL,
  `username` varchar(100) NOT NULL,
  `email` varchar(255) NOT NULL,
  `password` varchar(255) NOT NULL,
  `rol` varchar(50) NOT NULL,
  `estado` tinyint NOT NULL,
  PRIMARY KEY (`id`),
  UNIQUE KEY `username` (`username`),
  UNIQUE KEY `email` (`email`)
) ENGINE=InnoDB AUTO_INCREMENT=24 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `usuario`
--

LOCK TABLES `usuario` WRITE;
/*!40000 ALTER TABLE `usuario` DISABLE KEYS */;
INSERT INTO `usuario` VALUES (15,'nicole','Duarte ','nicole','nicoleduarte2003@gmail.com','$2a$10$KgWzDBiY3zViZYV8e0mqq.XFYH7pFajUDFzUB2S/qUEKEh9fM4Qmi','ADMIN',1),(23,'Ramiro Facundo ','Garcia','Tig2026','nicolasagustingarcia46@gmail.com','$2a$10$XwJ1ceIDaupvW2q9zUvwCe1ajb0MefmFxrgyt/5jPbqE2vKHVD06q','ADMIN',1);
/*!40000 ALTER TABLE `usuario` ENABLE KEYS */;
UNLOCK TABLES;
/*!40103 SET TIME_ZONE=@OLD_TIME_ZONE */;

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;

-- Dump completed on 2026-11-28 18:55:54
