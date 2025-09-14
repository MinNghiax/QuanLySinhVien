-- phpMyAdmin SQL Dump
-- version 5.2.1
-- https://www.phpmyadmin.net/
--
-- Máy chủ: 127.0.0.1:3306
-- Thời gian đã tạo: Th9 14, 2025 lúc 08:40 AM
-- Phiên bản máy phục vụ: 9.1.0
-- Phiên bản PHP: 8.3.14

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Cơ sở dữ liệu: `qlsinhvien`
--

-- --------------------------------------------------------

--
-- Cấu trúc bảng cho bảng `sinhvien`
--

DROP TABLE IF EXISTS `sinhvien`;
CREATE TABLE IF NOT EXISTS `sinhvien` (
  `maSV` varchar(10) COLLATE utf8mb4_unicode_ci NOT NULL,
  `hoTen` varchar(100) COLLATE utf8mb4_unicode_ci NOT NULL,
  `ngaySinh` date NOT NULL,
  `nganh` varchar(10) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `diemTB` double DEFAULT NULL,
  `lopSH` varchar(20) COLLATE utf8mb4_unicode_ci NOT NULL,
  PRIMARY KEY (`maSV`)
) ;

--
-- Đang đổ dữ liệu cho bảng `sinhvien`
--

INSERT INTO `sinhvien` (`maSV`, `hoTen`, `ngaySinh`, `nganh`, `diemTB`, `lopSH`) VALUES
('4551050122', 'Phùng Hà Giang', '2004-12-23', 'CNTT', 8, 'CNTT45D'),
('4551050125', 'Hoàng Văn Đông', '2005-01-10', 'CNTT', 7, 'CNTT45D'),
('4551050126', 'Ngô Thị Hạnh', '2003-07-25', 'CNTT', 8.7, 'CNTT45C'),
('4551090127', 'Đỗ Văn Khang', '2004-04-05', 'KTPM', 6.5, 'KTPM45'),
('4551090128', 'Bùi Thị Lan', '2002-03-12', 'KTPM', 7.9, 'KTPM45'),
('4551090129', 'Vũ Văn Minh', '2004-10-22', 'KTPM', 8.3, 'KTPM45'),
('4551050130', 'Nguyễn Thị Ngọc', '2003-06-14', 'CNTT', 9, 'CNTT45D'),
('4551090131', 'Trịnh Văn Quân', '2005-08-08', 'KTPM', 5.8, 'KTPM45'),
('4551050139', 'Tô Minh Nghĩa', '2004-12-06', 'CNTT', 7.2, 'CNTT45D'),
('4551050111', 'Hà Thị Châu', '2004-05-12', 'CNTT', 7.9, 'CNTT45A'),
('4551050034', 'Nguyễn Văn Hải', '2005-07-09', 'CNTT', 9, 'CNTT45B');
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
