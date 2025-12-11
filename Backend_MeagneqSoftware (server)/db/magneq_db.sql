-- MySQL dump 10.13  Distrib 8.0.43, for Win64 (x86_64)
--
-- Host: 127.0.0.1    Database: magneq_db
-- ------------------------------------------------------
-- Server version	8.0.43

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
-- Dumping data for table `applied_candidates`
--

LOCK TABLES `applied_candidates` WRITE;
/*!40000 ALTER TABLE `applied_candidates` DISABLE KEYS */;
/*!40000 ALTER TABLE `applied_candidates` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Dumping data for table `experience_form`
--

LOCK TABLES `experience_form` WRITE;
/*!40000 ALTER TABLE `experience_form` DISABLE KEYS */;
INSERT INTO `experience_form` VALUES (1,'shshs','4949','dhdhshsh','4949','sjsj','30','464646','sjsh','4646','2356','shshsj','1646',NULL),(2,'jeje','4949','dhdh','4949','AVINASH KUMAR PANDEY','djdj','4949','dnd','4646','2356','dudu','4656',NULL);
/*!40000 ALTER TABLE `experience_form` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Dumping data for table `frasher_form`
--

LOCK TABLES `frasher_form` WRITE;
/*!40000 ALTER TABLE `frasher_form` DISABLE KEYS */;
INSERT INTO `frasher_form` VALUES (1,'56','xjdj','86','8686','sjsjsj','jssjs','ajja','58','4644','56','4656','4646464','sjsj','susu','2354','88','8888','MG17616553874470');
/*!40000 ALTER TABLE `frasher_form` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Dumping data for table `interview_list`
--

LOCK TABLES `interview_list` WRITE;
/*!40000 ALTER TABLE `interview_list` DISABLE KEYS */;
INSERT INTO `interview_list` VALUES ('DOI1725','1','Full Stack .NET Deve','ASP.NET, React, SQL Server','End-to-end development of enterprise-grade web apps.','2025-10-08','2025-11-01','16:30:00'),('DOI6052','1','.NET Developer','C#, ASP.NET, SQL Server','Develop enterprise-level applications using ASP.NET MVC.','2025-10-04','2025-10-28','16:30:00'),('JAI1964','2','Java Backend Enginee','Java, Spring, Hibernate, JPA','Work on backend APIs and integration with databases.','2025-10-05','2025-10-29','16:30:00'),('JAI3029','2','Java Full Stack Deve','Java, Spring Boot, React, MySQL','Develop and maintain full-stack applications.','2025-10-09','2025-11-02','16:30:00'),('JAI4821','2','Java Developer','Java, Spring Boot, MySQL','Looking for Java Developer with experience in REST APIs and backend systems.','2025-10-01','2025-10-25','16:30:00'),('PYI2759','3','Python Developer','Python, Django, REST API','Responsible for building scalable web services using Django.','2025-10-02','2025-10-26','16:30:00'),('PYI4478','3','Data Analyst','Python, Pandas, NumPy, SQL','Analyze large datasets and generate insights for clients.','2025-10-06','2025-10-30','16:30:00'),('PYI5661','3','Machine Learning Eng','Python, TensorFlow, Scikit-learn','Implement ML models and deploy predictive systems.','2025-10-10','2025-11-03','16:30:00'),('REI8253','4','Frontend Engineer','React, Redux, TypeScript','Develop responsive UIs and integrate APIs with React.','2025-10-07','2025-10-31','16:30:00'),('REI9134','4','React Developer','React, JavaScript, HTML, CSS','Frontend developer skilled in React and UI design.','2025-10-03','2025-10-27','16:30:00'),('REI9140','4','React Native Develop','React Native, JavaScript, Expo','Develop cross-platform mobile apps using React Native.','2025-10-11','2025-11-04','16:30:00');
/*!40000 ALTER TABLE `interview_list` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Dumping data for table `skills`
--

LOCK TABLES `skills` WRITE;
/*!40000 ALTER TABLE `skills` DISABLE KEYS */;
INSERT INTO `skills` VALUES (1,'Dot Net'),(2,'Java'),(3,'Python'),(4,'React');
/*!40000 ALTER TABLE `skills` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Dumping data for table `users`
--

LOCK TABLES `users` WRITE;
/*!40000 ALTER TABLE `users` DISABLE KEYS */;
INSERT INTO `users` VALUES (1,'MG17615928964849','admin','AVINASH KUMAR PANDEY','7656787654','ap4180654@gmail.com','$2y$10$akd3bQvL4KtlSmWUR.J5KuNeEJDa8n6UKjUmk4kpTxASl9zNaBlFO','Sidhi','Madhya Pradesh','2025-10-27 13:51:36','0000'),(2,'MG17616553874470','user','Rakesh Kumar Singh','9085465869','rakesh@gmail.com','$2y$10$XqEd633rQ6qGBC1l6qmc9ebOYLM6k1aeE8UbesKfuVFqgue3JzBpe','Hyderabad','Telangana','2025-10-28 07:13:08','2354'),(3,'MG17617240135644676','user','Vikash Agrawal','9658965478','vikash@gmail.com','$2a$10$OpUxvH6aUGsLnNUPBBl3MegFqhkiQIXJoO1t5lUA9.k5/snZrWGHm','Satna','Madhya Pradesh','2025-10-29 07:46:53','5678'),(4,'MG17617976788294832','user','Ravi','9854785698','ravi@gmail.com','$2a$10$xUvJWhg9u6CM.aNpVi4/..l2SKRr.cvziBOjMKjZlfSgU8n3DU6rC','sidhi','Madhya Pradesh','2025-10-30 04:14:39','4356');
/*!40000 ALTER TABLE `users` ENABLE KEYS */;
UNLOCK TABLES;
/*!40103 SET TIME_ZONE=@OLD_TIME_ZONE */;

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;

-- Dump completed on 2025-12-12  0:16:29
