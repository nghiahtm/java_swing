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
-- Table structure for table `Books`
--

DROP TABLE IF EXISTS `books`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `books` (
  `title` text,
  `name` varchar(200) DEFAULT NULL,
  `publish_year` int DEFAULT NULL,
  `id_publisher` int DEFAULT NULL,
  `insb_code` varchar(13) NOT NULL,
  `id_book` int NOT NULL AUTO_INCREMENT,
  `id_genre` int DEFAULT NULL,
  `id_author` int DEFAULT NULL,
  `selling_price` int DEFAULT NULL,
  `quantity` int DEFAULT NULL,
  PRIMARY KEY (`id_book`),
  UNIQUE KEY `insb_code_UNIQUE` (`insb_code`),
  KEY `fk_publisher_idx` (`id_publisher`),
  KEY `fk_gernes_idx` (`id_genre`),
  KEY `fk_new_author` (`id_author`),
  CONSTRAINT `fk_gernes` FOREIGN KEY (`id_genre`) REFERENCES `genres` (`id_genre`),
  CONSTRAINT `fk_new_author` FOREIGN KEY (`id_author`) REFERENCES `authors` (`id_author`),
  CONSTRAINT `fk_publisher` FOREIGN KEY (`id_publisher`) REFERENCES `publishers` (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=15 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `Books`
--

LOCK TABLES `books` WRITE;
/*!40000 ALTER TABLE `Books` DISABLE KEYS */;
INSERT INTO `books` (title,name,publish_year,id_publisher,insb_code,id_genre,id_author,selling_price,quantity) VALUES
('Câu chuyện tình yêu tuổi học trò đầy tiếc nuối của Ngạn và Hà Lan ở làng Đo Đo.','Mắt biếc',1990,2,'9786041000018',1,1,110000,25),
('Hồi ức hồn nhiên, dí dỏm của cậu bé Mùi về những ngày thơ ấu bên bạn bè.','Cho tôi xin một vé đi tuổi thơ',2008,2,'9786041000025',1,1,85000,30),
('Bức tranh làng quê Việt Nam yên bình với tình anh em và những rung động đầu đời.','Tôi thấy hoa vàng trên cỏ xanh',2010,2,'9786041000032',1,1,125000,18),
('Mối tình học trò trong sáng đan xen giữa ký ức tuổi thơ và hiện tại.','Cô gái đến từ hôm qua',1989,2,'9786041000049',1,1,90000,22),
('Những cuộc phiêu lưu vui nhộn của bộ ba Quý ròm, Tiểu Long và nhỏ Hạnh.','Kính vạn hoa (Tập 1)',1995,1,'9786041000056',3,1,45000,40),
('Bi kịch của người nông dân bị xã hội cũ đẩy vào bước đường lưu manh hóa.','Chí Phèo',1941,3,'9786041000063',1,2,40000,35),
('Câu chuyện cảm động về người nông dân nghèo giàu lòng tự trọng và con chó Vàng.','Lão Hạc',1943,3,'9786041000070',1,2,35000,45),
('Những trăn trở và bế tắc của người trí thức nghèo trong xã hội cũ.','Sống mòn',1956,3,'9786041000087',1,2,70000,14),
('Hành trình phiêu lưu trưởng thành đầy bài học của chú Dế Mèn và bạn bè.','Dế Mèn phiêu lưu ký',1941,1,'9786041000094',3,3,55000,50),
('Cuộc đời cơ cực và khát vọng tự do của đôi vợ chồng người Mông ở Tây Bắc.','Vợ chồng A Phủ',1952,3,'9786041000100',1,3,45000,28),
('Kiệt tác truyện thơ Nôm kể về cuộc đời tài hoa bạc mệnh của Thúy Kiều.','Truyện Kiều',2015,7,'9786041000117',1,4,60000,32),
('Tiểu thuyết trào phúng phê phán xã hội thượng lưu lố lăng thời Pháp thuộc.','Số đỏ',1936,3,'9786041000124',1,5,75000,20),
('Bức tranh hiện thực cay đắng về nỗi khổ của người nông dân trước nạn sưu thuế.','Bước đường cùng',1938,3,'9786041000131',1,6,50000,16),
('Giáo sư Robert Langdon giải mã bí ẩn cổ xưa ẩn giấu trong các tác phẩm nghệ thuật.','Mật mã Da Vinci',2003,4,'9786041000148',4,7,159000,27),
('Cuộc chạy đua nghẹt thở ngăn chặn âm mưu hủy diệt thành Vatican.','Thiên thần và ác quỷ',2000,4,'9786041000155',4,7,169000,19),
('Hành trình lần theo manh mối từ kiệt tác của Dante để cứu nhân loại khỏi thảm họa.','Hỏa ngục',2013,4,'9786041000162',4,7,179000,15),
('Cậu bé mồ côi khám phá thế giới phép thuật và nhập học tại trường Hogwarts.','Harry Potter và Hòn đá Phù thủy',1997,2,'9786041000179',8,8,150000,38),
('Năm học thứ hai đầy bí ẩn với lời nguyền về Phòng chứa Bí mật tại Hogwarts.','Harry Potter và Phòng chứa Bí mật',1998,2,'9786041000186',8,8,160000,33),
('Harry đối mặt với tù nhân vượt ngục bí ẩn và khám phá quá khứ của cha mẹ.','Harry Potter và Tên tù nhân ngục Azkaban',1999,2,'9786041000193',8,8,180000,29),
('Câu chuyện tuổi trẻ nhiều mất mát, cô đơn và hoài niệm tại Tokyo thập niên 1960.','Rừng Na Uy',1987,6,'9786041000209',2,9,135000,24),
('Hai số phận kỳ lạ đan xen giữa đời thực và mộng ảo trên hành trình tìm lại chính mình.','Kafka bên bờ biển',2002,6,'9786041000216',2,9,165000,12),
('Hành trình đi tìm kho báu và ý nghĩa cuộc đời của chàng chăn cừu Santiago.','Nhà giả kim',1988,6,'9786041000223',2,10,79000,48),
('Cẩm nang kinh điển về nghệ thuật giao tiếp, ứng xử và tạo thiện cảm với mọi người.','Đắc nhân tâm',1936,5,'9786041000230',5,11,86000,44),
('Những phương pháp thiết thực giúp vượt qua lo âu và sống tích cực hơn mỗi ngày.','Quẳng gánh lo đi và vui sống',1948,5,'9786041000247',5,11,92000,36),
('Hành trình tiến hóa và phát triển của loài người từ thời tiền sử đến hiện đại.','Sapiens: Lược sử loài người',2011,6,'9786041000254',7,12,199000,21),
('Dự phóng về tương lai nhân loại trước sự phát triển của công nghệ và trí tuệ nhân tạo.','Homo Deus: Lược sử tương lai',2015,6,'9786041000261',7,12,209000,11),
('Giới thiệu dễ hiểu về nguồn gốc vũ trụ, lỗ đen, thời gian và thuyết tương đối.','Lược sử thời gian',1988,2,'9786041000278',6,13,115000,26),
('Khám phá những lý thuyết vật lý hiện đại về không gian, thời gian và vũ trụ.','Vũ trụ trong vỏ hạt dẻ',2001,2,'9786041000285',6,13,145000,13),
('Tiểu thuyết phản địa đàng về xã hội toàn trị nơi mọi hành động đều bị giám sát.','1984',1949,4,'9786041000292',2,14,108000,31),
('Truyện ngụ ngôn châm biếm sâu cay về quyền lực và sự tha hóa trong xã hội.','Trại súc vật',1945,4,'9786041000308',2,14,68000,39),
('Thám tử Hercule Poirot điều tra vụ án mạng bí ẩn trên chuyến tàu bị kẹt trong tuyết.','Án mạng trên chuyến tàu tốc hành Phương Đông',1934,2,'9786041000315',4,15,98000,17),
('Mười người xa lạ bị mời đến hòn đảo biệt lập và lần lượt trở thành nạn nhân bí ẩn.','Mười người da đen nhỏ',1939,2,'9786041000322',4,15,95000,23);
/*!40000 ALTER TABLE `Books` ENABLE KEYS */;
UNLOCK TABLES;
/*!40103 SET TIME_ZONE=@OLD_TIME_ZONE */;

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;

-- Dump completed on 2023-11-28 18:10:11
