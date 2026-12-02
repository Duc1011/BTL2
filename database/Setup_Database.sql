-- =================================================================
-- SCRIPT SETUP DATABASE HOÀN CHỈNH CHO HỆ THỐNG QUẢN LÝ SINH VIÊN
-- =================================================================

-- Tạo database nếu chưa có
CREATE DATABASE IF NOT EXISTS qlsinhvien_db;
USE qlsinhvien_db;

-- Xóa các bảng cũ nếu có (theo thứ tự dependency)
DROP TABLE IF EXISTS KETQUA;
DROP TABLE IF EXISTS SINHVIEN;
DROP TABLE IF EXISTS LOP;
DROP TABLE IF EXISTS KHOA;
DROP TABLE IF EXISTS MONHOC;
DROP TABLE IF EXISTS USERS;

-- Xóa procedures và functions cũ
DROP PROCEDURE IF EXISTS sp_InsertSinhVien;
DROP PROCEDURE IF EXISTS sp_UpdateSinhVien;
DROP PROCEDURE IF EXISTS sp_DeleteSinhVien;
DROP PROCEDURE IF EXISTS sp_ListSinhVienByLop;
DROP PROCEDURE IF EXISTS sp_ThongKeSinhVienDatMon;
DROP FUNCTION IF EXISTS fn_TinhDiemTrungBinh;
DROP FUNCTION IF EXISTS fn_XepLoaiHocLuc;

-- Xóa triggers cũ
DROP TRIGGER IF EXISTS trg_AfterInsertSinhVien;
DROP TRIGGER IF EXISTS trg_AfterDeleteSinhVien;
DROP TRIGGER IF EXISTS trg_BeforeDeleteSinhVien;

