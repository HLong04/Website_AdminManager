-- MySQL dump 10.13  Distrib 8.0.42, for Win64 (x86_64)
--
-- Host: localhost    Database: customermanagement
-- ------------------------------------------------------
-- Server version	8.0.42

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
-- Table structure for table `customers`
--

DROP TABLE IF EXISTS `customers`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `customers` (
  `id` int NOT NULL AUTO_INCREMENT,
  `firstName` varchar(50) NOT NULL,
  `lastName` varchar(50) NOT NULL,
  `birthDate` date DEFAULT NULL,
  `email` varchar(100) DEFAULT NULL,
  `phone` varchar(20) DEFAULT NULL,
  `address` varchar(255) DEFAULT NULL,
  `description` text,
  PRIMARY KEY (`id`),
  UNIQUE KEY `email` (`email`)
) ENGINE=InnoDB AUTO_INCREMENT=44 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `customers`
--

LOCK TABLES `customers` WRITE;
/*!40000 ALTER TABLE `customers` DISABLE KEYS */;
INSERT INTO `customers` VALUES (1,'Long','Nguyen','2004-05-12','long1@gmail.com','0901000001','Gia Lai','Sinh viên IT'),(2,'An','Tran','2003-11-20','an2@gmail.com','0901000002','Hà Nội','Backend Java'),(3,'Minh','Le','2005-01-08','minh3@gmail.com','0901000003','Đà Nẵng','Frontend Dev'),(4,'Huy','Pham','2002-07-30','huy4@gmail.com','0901000004','TP.HCM','Fullstack Dev'),(5,'Linh','Vo','2004-09-15','linh5@gmail.com','0901000005','Huế','UI/UX Designer'),(6,'Nam','Nguyen','2001-02-11','nam6@gmail.com','0901000006','Cần Thơ','Tester'),(7,'Trang','Pham','2002-06-25','trang7@gmail.com','0901000007','Hải Phòng','QA Engineer'),(8,'Khoa','Le','2003-03-19','khoa8@gmail.com','0901000008','Quảng Nam','Java Dev'),(9,'Phuc','Tran','2000-12-01','phuc9@gmail.com','0901000009','Bình Dương','System Admin'),(10,'Nhi','Vo','2004-08-22','nhi10@gmail.com','0901000010','Đồng Nai','Designer'),(11,'Duy','Nguyen','2003-04-10','duy11@gmail.com','0901000011','Gia Lai','React Dev'),(12,'Vy','Le','2005-10-05','vy12@gmail.com','0901000012','Hà Nội','Marketing'),(13,'Hao','Tran','2001-09-09','hao13@gmail.com','0901000013','Đà Lạt','Photographer'),(14,'Thao','Pham','2002-01-17','thao14@gmail.com','0901000014','Huế','HR'),(15,'Quang','Vo','2000-11-29','quang15@gmail.com','0901000015','TP.HCM','DevOps'),(16,'Bao','Nguyen','2003-07-21','bao16@gmail.com','0901000016','Vũng Tàu','Security'),(17,'Lan','Tran','2004-02-13','lan17@gmail.com','0901000017','Hà Nội','Teacher'),(18,'Tien','Le','2001-05-06','tien18@gmail.com','0901000018','Đà Nẵng','Mobile Dev'),(19,'Hung','Pham','2002-09-28','hung19@gmail.com','0901000019','Quảng Ngãi','Backend Dev'),(20,'My','Vo','2005-12-30','my20@gmail.com','0901000020','Huế','Student'),(21,'Son','Nguyen','2000-06-18','son21@gmail.com','0901000021','Gia Lai','Game Dev'),(22,'Diep','Le','2003-08-03','diep22@gmail.com','0901000022','Hà Nội','Content Creator'),(23,'Tuan','Tran','2002-10-11','tuan23@gmail.com','0901000023','TP.HCM','Data Analyst'),(24,'Yen','Pham','2004-03-27','yen24@gmail.com','0901000024','Đà Nẵng','SEO'),(25,'Kiet','Vo','2001-01-14','kiet25@gmail.com','0901000025','Cần Thơ','Cloud Engineer'),(26,'Phuong','Nguyen','2003-12-02','phuong26@gmail.com','0901000026','Huế','Nurse'),(27,'Dat','Le','2000-07-07','dat27@gmail.com','0901000027','Bình Thuận','Driver'),(28,'Ha','Tran','2005-04-16','ha28@gmail.com','0901000028','Hà Nội','Student'),(29,'Trung','Pham','2002-02-23','trung29@gmail.com','0901000029','Đồng Nai','Mechanic'),(30,'Loi','Vo','2001-09-12','loi30@gmail.com','0901000030','Gia Lai','Farmer'),(31,'Nhan','Nguyen','2003-11-01','nhan31@gmail.com','0901000031','Quảng Trị','Teacher'),(32,'Uyen','Le','2004-06-20','uyen32@gmail.com','0901000032','TP.HCM','Accountant'),(33,'Binh','Tran','2002-08-08','binh33@gmail.com','0901000033','Đà Nẵng','Architect'),(34,'Hien','Pham','2001-03-15','hien34@gmail.com','0901000034','Huế','Doctor'),(35,'Khanh','Vo','2005-05-25','khanh35@gmail.com','0901000035','Hà Nội','Student'),(36,'Tai','Nguyen','2000-10-19','tai36@gmail.com','0901000036','Cần Thơ','Engineer'),(37,'Oanh','Le','2003-01-09','oanh37@gmail.com','0901000037','Gia Lai','Teacher'),(38,'Duc','Tran','2002-12-12','duc38@gmail.com','0901000038','TP.HCM','Backend Dev');
/*!40000 ALTER TABLE `customers` ENABLE KEYS */;
UNLOCK TABLES;
/*!40103 SET TIME_ZONE=@OLD_TIME_ZONE */;

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;

-- Dump completed on 2026-04-21 15:40:24
