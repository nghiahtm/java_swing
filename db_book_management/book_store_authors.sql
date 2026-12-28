-- MySQL dump 10.13  Distrib 8.0.31, for macos12 (x86_64)
--
-- Host: 127.0.0.1    Database: book_store
-- ------------------------------------------------------
-- Server version	8.0.31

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
-- Table structure for table `authors`
--

DROP TABLE IF EXISTS `authors`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `authors` (
  `id_author` int NOT NULL AUTO_INCREMENT,
  `name` varchar(45) DEFAULT NULL,
  `date` date DEFAULT NULL,
  `title` text,
  PRIMARY KEY (`id_author`)
) ENGINE=InnoDB AUTO_INCREMENT=8 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `authors`
--

LOCK TABLES `authors` WRITE;
/*!40000 ALTER TABLE `authors` DISABLE KEYS */;
INSERT INTO `authors` VALUES (1,'Nguyễn Nhật Ánh','1955-05-07','Nhà văn Việt Nam nổi tiếng với các tác phẩm viết về tuổi thơ và học trò.'),(2,'Nam Cao','1915-10-29','Nhà văn hiện thực xuất sắc của văn học Việt Nam trước Cách mạng tháng Tám.'),(3,'Tô Hoài','1920-09-27','Nhà văn Việt Nam gắn bó với đề tài thiếu nhi và miền núi phía Bắc.'),(4,'Nguyễn Du','1766-01-03','Đại thi hào dân tộc Việt Nam, tác giả Truyện Kiều.'),(5,'Vũ Trọng Phụng','1912-10-20','Nhà văn trào phúng tiêu biểu của văn học Việt Nam hiện đại.'),(6,'Nguyễn Công Hoan','1903-03-06','Nhà văn hiện thực phê phán nổi tiếng với truyện ngắn châm biếm.'),(7,'Dan Brown','1964-06-22','Nhà văn Mỹ nổi tiếng với dòng tiểu thuyết trinh thám ly kỳ.'),(8,'J.K. Rowling','1965-07-31','Nữ nhà văn người Anh, tác giả bộ truyện Harry Potter.'),(9,'Haruki Murakami','1949-01-12','Nhà văn Nhật Bản nổi tiếng với văn phong siêu thực và giàu chất thơ.'),(10,'Paulo Coelho','1947-08-24','Nhà văn Brazil nổi tiếng với các tác phẩm giàu tính triết lý.'),(11,'Dale Carnegie','1888-11-24','Tác giả và diễn giả người Mỹ về nghệ thuật giao tiếp và phát triển bản thân.'),(12,'Yuval Noah Harari','1976-02-24','Nhà sử học và tác giả nổi tiếng với các sách về lịch sử nhân loại.'),(13,'Stephen Hawking','1942-01-08','Nhà vật lý lý thuyết và vũ trụ học người Anh.'),(14,'George Orwell','1903-06-25','Nhà văn người Anh nổi tiếng với các tiểu thuyết phản địa đàng.'),(15,'Agatha Christie','1890-09-15','Nữ nhà văn Anh được mệnh danh là nữ hoàng truyện trinh thám.');
/*!40000 ALTER TABLE `authors` ENABLE KEYS */;
UNLOCK TABLES;
/*!40103 SET TIME_ZONE=@OLD_TIME_ZONE */;

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;

-- Dump completed on 2023-11-28 18:10:10
