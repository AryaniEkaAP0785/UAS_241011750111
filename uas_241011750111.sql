-- --------------------------------------------------------
-- Host:                         127.0.0.1
-- Server version:               8.0.30 - MySQL Community Server - GPL
-- Server OS:                    Win64
-- HeidiSQL Version:             12.1.0.6537
-- --------------------------------------------------------

/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET NAMES utf8 */;
/*!50503 SET NAMES utf8mb4 */;
/*!40103 SET @OLD_TIME_ZONE=@@TIME_ZONE */;
/*!40103 SET TIME_ZONE='+00:00' */;
/*!40014 SET @OLD_FOREIGN_KEY_CHECKS=@@FOREIGN_KEY_CHECKS, FOREIGN_KEY_CHECKS=0 */;
/*!40101 SET @OLD_SQL_MODE=@@SQL_MODE, SQL_MODE='NO_AUTO_VALUE_ON_ZERO' */;
/*!40111 SET @OLD_SQL_NOTES=@@SQL_NOTES, SQL_NOTES=0 */;


-- Dumping database structure for uas_241011750111
CREATE DATABASE IF NOT EXISTS `uas_241011750111` /*!40100 DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci */ /*!80016 DEFAULT ENCRYPTION='N' */;
USE `uas_241011750111`;

-- Dumping structure for table uas_241011750111.tb_login
CREATE TABLE IF NOT EXISTS `tb_login` (
  `username` varchar(30) NOT NULL,
  `password` varchar(50) NOT NULL,
  PRIMARY KEY (`username`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

-- Dumping data for table uas_241011750111.tb_login: ~0 rows (approximately)
INSERT INTO `tb_login` (`username`, `password`) VALUES
	('admin', 'admin123');

-- Dumping structure for table uas_241011750111.tb_obat
CREATE TABLE IF NOT EXISTS `tb_obat` (
  `kode_obat` varchar(10) NOT NULL,
  `nama_obat` varchar(100) NOT NULL,
  `jenis` varchar(20) DEFAULT NULL,
  `produsen` varchar(100) DEFAULT NULL,
  `tgl_kadaluarsa` date DEFAULT NULL,
  `kategori` varchar(30) DEFAULT NULL,
  `stok` int DEFAULT NULL,
  `harga` decimal(12,0) DEFAULT NULL,
  `keterangan` text,
  PRIMARY KEY (`kode_obat`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

-- Dumping data for table uas_241011750111.tb_obat: ~10 rows (approximately)
INSERT INTO `tb_obat` (`kode_obat`, `nama_obat`, `jenis`, `produsen`, `tgl_kadaluarsa`, `kategori`, `stok`, `harga`, `keterangan`) VALUES
	('AK001', 'Termometer Digital', 'Alat Kesehatan', 'Omron', '2030-01-01', 'Alat', 20, 45000, 'Ukur suhu badan'),
	('AK002', 'Masker Medis Sensi', 'Alat Kesehatan', 'Arista Latindo', '2026-12-13', 'Alat', 20, 15000, 'Masker pelindung'),
	('AK003', 'Hansaplast 10 pcs', 'Alat Kesehatan', 'Niki', '2026-11-01', 'Alat', 50, 2000, 'Menutup Luka'),
	('AK004', 'Alkohol 70%', 'Alat Kesehatan', 'OneMed', '2026-10-12', 'Tablet', 10, 20000, 'Antiseptik'),
	('AK005', 'Infus', 'Alat Kesehatan', 'Ytta', '2030-12-14', 'Alat', 100, 80000, 'Cairan infus'),
	('OB001', 'Paracetamol 500mg', 'Obat', 'Kimia Farma', '2027-12-12', 'Tablet', 100, 5000, 'Pereda demam'),
	('OB002', 'Sanmol 500 mg', 'Obat', 'Sanbe farma', '2031-12-13', 'Tablet', 600, 5000, 'Pereda demam'),
	('OB003', 'Tolak Angin cair', 'Obat', 'Sidomuncul', '2029-12-08', 'Sirup', 300, 5000, 'Meredakan masuk angin'),
	('OB004', 'Betadine', 'Obat', 'King kong', '2028-12-08', 'Sirup', 600, 15000, 'Obat luka'),
	('OB005', 'Antangin tablet', 'Obat', 'Sidomuncul', '2026-12-06', 'Tablet', 20, 5000, 'Meredakan masuk angin');

/*!40103 SET TIME_ZONE=IFNULL(@OLD_TIME_ZONE, 'system') */;
/*!40101 SET SQL_MODE=IFNULL(@OLD_SQL_MODE, '') */;
/*!40014 SET FOREIGN_KEY_CHECKS=IFNULL(@OLD_FOREIGN_KEY_CHECKS, 1) */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40111 SET SQL_NOTES=IFNULL(@OLD_SQL_NOTES, 1) */;
