-- MySQL dump 10.13  Distrib 8.0.42, for Win64 (x86_64)
--
-- Host: localhost    Database: dbexcersise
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
-- Table structure for table `chi_tiet_su_dung_dv`
--

DROP TABLE IF EXISTS `chi_tiet_su_dung_dv`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `chi_tiet_su_dung_dv` (
  `MaDatPhong` varchar(50) NOT NULL,
  `MaDV` varchar(50) NOT NULL,
  `SoLuong` int DEFAULT NULL,
  PRIMARY KEY (`MaDatPhong`,`MaDV`),
  KEY `MaDV` (`MaDV`),
  CONSTRAINT `chi_tiet_su_dung_dv_ibfk_1` FOREIGN KEY (`MaDatPhong`) REFERENCES `dat_phong` (`MaDatPhong`),
  CONSTRAINT `chi_tiet_su_dung_dv_ibfk_2` FOREIGN KEY (`MaDV`) REFERENCES `dich_vu_di_kem` (`MaDV`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `chi_tiet_su_dung_dv`
--

LOCK TABLES `chi_tiet_su_dung_dv` WRITE;
/*!40000 ALTER TABLE `chi_tiet_su_dung_dv` DISABLE KEYS */;
INSERT INTO `chi_tiet_su_dung_dv` VALUES ('DP001','DV001',3),('DP001','DV002',2),('DP002','DV004',2),('DP002','DV005',2),('DP003','DV001',5),('DP003','DV003',3),('DP006','DV008',5),('DP006','DV011',2),('DP007','DV006',2),('DP007','DV008',12),('DP007','DV009',1),('DP007','DV010',1),('DP008','DV001',4),('DP008','DV002',3),('DP010','DV006',2),('DP010','DV007',3),('DP011','DV012',2),('DP013','DV005',4),('DP013','DV008',10),('DP014','DV001',2),('DP014','DV003',5),('DP016','DV004',2),('DP018','DV005',2),('DP018','DV009',1),('DP020','DV006',4),('DP020','DV010',2),('DP021','DV001',5),('DP021','DV002',3),('DP022','DV003',2),('DP023','DV004',1),('DP023','DV005',4);
/*!40000 ALTER TABLE `chi_tiet_su_dung_dv` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `dat_phong`
--

DROP TABLE IF EXISTS `dat_phong`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `dat_phong` (
  `MaDatPhong` varchar(50) NOT NULL,
  `MaPhong` varchar(50) DEFAULT NULL,
  `MaKH` varchar(50) DEFAULT NULL,
  `NgayDat` date DEFAULT NULL,
  `GioBatDau` time DEFAULT NULL,
  `GioKetThuc` time DEFAULT NULL,
  `TienDatCoc` int DEFAULT NULL,
  `GhiChu` varchar(255) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci DEFAULT NULL,
  `TrangThaiDat` varchar(50) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci DEFAULT NULL,
  PRIMARY KEY (`MaDatPhong`),
  KEY `MaPhong` (`MaPhong`),
  KEY `MaKH` (`MaKH`),
  CONSTRAINT `dat_phong_ibfk_1` FOREIGN KEY (`MaPhong`) REFERENCES `phong` (`MaPhong`),
  CONSTRAINT `dat_phong_ibfk_2` FOREIGN KEY (`MaKH`) REFERENCES `khach_hang` (`MaKH`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `dat_phong`
--

LOCK TABLES `dat_phong` WRITE;
/*!40000 ALTER TABLE `dat_phong` DISABLE KEYS */;
INSERT INTO `dat_phong` VALUES ('DP001','P001','KH001','2024-05-01','14:00:00','12:00:00',200000,'Khách check-in sớm 30p','Đã thanh toán'),('DP002','P003','KH002','2024-05-05','14:00:00','12:00:00',500000,'Chuẩn bị sẵn xe đưa đón sân bay','Đang thuê'),('DP003','P005','KH003','2024-05-10','15:00:00','12:00:00',1000000,'Gia đình có trẻ nhỏ, cần thêm nôi','Đã đặt'),('DP005','P004','KH005','2024-05-20','14:00:00','12:00:00',500000,'Yêu cầu phòng tầng cao, không hút thuốc','Đã đặt'),('DP006','P006','KH006','2024-06-01','12:00:00','12:00:00',0,'Khách đi công tác','Đã thanh toán'),('DP007','P009','KH007','2024-06-02','14:00:00','12:00:00',2000000,'Khách VIP','Đã thanh toán'),('DP008','P008','KH008','2024-06-05','14:30:00','12:00:00',500000,'Check-in muộn','Đang thuê'),('DP010','P010','KH010','2024-06-15','13:00:00','12:00:00',1000000,'Trăng mật, cần chuẩn bị rượu vang','Đã đặt'),('DP011','P001','KH011','2024-06-16','14:00:00','12:00:00',200000,'','Đã thanh toán'),('DP012','P003','KH012','2024-06-20','15:00:00','12:00:00',500000,'','Đã đặt'),('DP013','P012','KH013','2024-06-25','14:00:00','12:00:00',1000000,'Gia đình đông người','Đã đặt'),('DP014','P006','KH014','2024-07-01','14:00:00','12:00:00',0,'Khách quen','Đang thuê'),('DP015','P011','KH015','2024-07-05','14:00:00','12:00:00',200000,'','Đã đặt'),('DP016','P002','KH006','2024-07-10','14:00:00','12:00:00',500000,'Quay lại lần 2','Đã đặt'),('DP017','P008','KH007','2024-07-15','12:00:00','12:00:00',1000000,'','Đã đặt'),('DP018','P004','KH001','2024-05-25','14:00:00','12:00:00',500000,'','Đã thanh toán'),('DP020','P009','KH005','2024-08-01','14:00:00','12:00:00',2000000,'Sinh nhật','Đã đặt'),('DP021','P001','KH001','2016-08-15','14:00:00','12:00:00',200000,'Khách hàng năm 2016','Đã thanh toán'),('DP022','P003','KH002','2017-10-20','14:00:00','12:00:00',500000,'Khách hàng năm 2017','Đã thanh toán'),('DP023','P005','KH005','2016-12-25','15:00:00','12:00:00',1000000,'Khách đặt dịp Noel 2016','Đã thanh toán'),('DP024','P003','KH004','2024-09-01','14:00:00','12:00:00',500000,'Khách đặt trước cho tháng 9','Đã đặt'),('DP025','P003','KH007','2024-10-05','14:00:00','12:00:00',500000,'Khách đặt trước cho tháng 10','Đã đặt'),('DP026','P005','KH008','2024-11-20','14:00:00','12:00:00',1000000,'Gia đình đi nghỉ đông','Đã đặt'),('DP027','P005','KH009','2024-12-30','14:00:00','12:00:00',2000000,'Khách đặt đón giao thừa','Đã đặt'),('DP028','P016','KH016','2024-11-01','19:00:00','22:00:00',500000,'Đặt phòng hát','Đã thanh toán'),('DP029','P001','KH017','2024-11-02','14:00:00','12:00:00',0,'Thuê phòng ngủ','Đã đặt');
/*!40000 ALTER TABLE `dat_phong` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `dich_vu_di_kem`
--

DROP TABLE IF EXISTS `dich_vu_di_kem`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `dich_vu_di_kem` (
  `MaDV` varchar(50) NOT NULL,
  `TenDV` varchar(100) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci DEFAULT NULL,
  `DonViTinh` varchar(50) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci DEFAULT NULL,
  `DonGia` int DEFAULT NULL,
  PRIMARY KEY (`MaDV`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `dich_vu_di_kem`
--

LOCK TABLES `dich_vu_di_kem` WRITE;
/*!40000 ALTER TABLE `dich_vu_di_kem` DISABLE KEYS */;
INSERT INTO `dich_vu_di_kem` VALUES ('DV001','Nước suối Aquafina','Chai',15000),('DV002','Mì ly Hảo Hảo','Ly',20000),('DV003','Giặt ủi quần áo','Kg',30000),('DV004','Thuê xe máy tay ga','Ngày',150000),('DV005','Ăn sáng Buffet','Suất',100000),('DV006','Massage Body','Giờ',350000),('DV007','Thuê xe ô tô 4 chỗ','Ngày',800000),('DV008','Bia Heineken','Lon',30000),('DV009','Trái cây dĩa','Phần',150000),('DV010','Đưa đón sân bay','Chuyến',250000),('DV011','Nước ngọt Coca Cola','Lon',20000),('DV012','Bò húc (Redbull)','Lon',25000);
/*!40000 ALTER TABLE `dich_vu_di_kem` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `khach_hang`
--

DROP TABLE IF EXISTS `khach_hang`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `khach_hang` (
  `MaKH` varchar(50) NOT NULL,
  `TenKH` varchar(100) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci DEFAULT NULL,
  `DiaChi` varchar(255) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci DEFAULT NULL,
  `SoDT` varchar(15) DEFAULT NULL,
  PRIMARY KEY (`MaKH`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `khach_hang`
--

LOCK TABLES `khach_hang` WRITE;
/*!40000 ALTER TABLE `khach_hang` DISABLE KEYS */;
INSERT INTO `khach_hang` VALUES ('KH001','Nguyễn Văn An','Hà Nội','0901234567'),('KH002','Trần Thị Bích','Đà Nẵng','0912345678'),('KH003','Lê Văn Cường','TP. Hồ Chí Minh','0923456789'),('KH004','Phạm Thị Dung','Thừa Thiên Huế','0934567890'),('KH005','Hoàng Văn Em','Hải Phòng','0945678901'),('KH006','Đinh Văn Phong','Nha Trang','0956789012'),('KH007','Vũ Thị Lan','Hà Nội','0967890123'),('KH008','Bùi Xuân Huấn','Lào Cai','0978901234'),('KH009','Lý Hải','TP. Hồ Chí Minh','0989012345'),('KH010','Ngô Thanh Vân','Cần Thơ','0990123456'),('KH011','Trịnh Công Sơn','Thừa Thiên Huế','0812345678'),('KH012','Mai Phương Thúy','Đà Nẵng','0823456789'),('KH013','Đỗ Hùng Dũng','Hà Nội','0834567890'),('KH014','Nguyễn Quang Hải','Hà Nội','0845678901'),('KH015','Trần Thanh Tâm','Gia Lai','0856789012'),('KH016','Lê Minh Trí','Khu đô thị sinh thái Hoa xuan, Đà Nẵng','0909888777'),('KH017','Phạm Thu Thủy','Phường Hòa Xuân, Cẩm Lệ','0911222333');
/*!40000 ALTER TABLE `khach_hang` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `phong`
--

DROP TABLE IF EXISTS `phong`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `phong` (
  `MaPhong` varchar(50) NOT NULL,
  `LoaiPhong` varchar(50) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci DEFAULT NULL,
  `SoKhachToiDa` int DEFAULT NULL,
  `GiaPhong` int DEFAULT NULL,
  `MoTa` varchar(255) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci DEFAULT NULL,
  PRIMARY KEY (`MaPhong`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `phong`
--

LOCK TABLES `phong` WRITE;
/*!40000 ALTER TABLE `phong` DISABLE KEYS */;
INSERT INTO `phong` VALUES ('P001','Standard',2,500000,'Phòng tiêu chuẩn 1 giường đôi, không cửa sổ'),('P002','Standard',2,500000,'Phòng tiêu chuẩn 2 giường đơn'),('P003','Superior',2,700000,'Phòng cao cấp, có cửa sổ view thành phố'),('P004','Deluxe',3,1000000,'Phòng sang trọng, có ban công view biển'),('P005','Suite',4,2000000,'Phòng gia đình cỡ lớn, đầy đủ tiện nghi bếp'),('P006','Standard',1,300000,'Phòng đơn tiêu chuẩn, giường 1m2'),('P007','Superior',3,850000,'Phòng cao cấp 3 giường đơn'),('P008','Deluxe',2,1200000,'Phòng sang trọng, bồn tắm massage'),('P009','President',4,5000000,'Phòng Tổng thống, diện tích 100m2, view toàn thành phố'),('P010','Suite',2,2500000,'Phòng trăng mật, trang trí hoa hồng'),('P011','Standard',2,500000,'Phòng tiêu chuẩn 1 giường đôi, tầng trệt'),('P012','Deluxe',4,1500000,'Phòng sang trọng 2 giường đôi lớn'),('P013','Dormitory',12,1520000,'Phòng tập thể giường tầng cho nhóm bạn'),('P014','Villa',15,8020000,'Biệt thự nguyên căn cho đại gia đình, có hồ bơi'),('P015','Conference',20,5020000,'Phòng sinh hoạt chung kết hợp hội nghị'),('P016','Karaoke',15,300000,'Phòng VIP âm thanh chuẩn, cách âm tốt');
/*!40000 ALTER TABLE `phong` ENABLE KEYS */;
UNLOCK TABLES;
/*!40103 SET TIME_ZONE=@OLD_TIME_ZONE */;

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;

-- Dump completed on 2026-04-17  0:13:13
