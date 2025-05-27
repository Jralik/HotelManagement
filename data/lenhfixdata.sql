IF OBJECT_ID('Seq_KhuyenMai', 'SO') IS NOT NULL
    DROP SEQUENCE Seq_KhuyenMai;
-- Sequence mã khuyến mãi (nếu cần auto tăng mã số)
CREATE SEQUENCE Seq_KhuyenMai  
    AS INT  
    START WITH 1  
    INCREMENT BY 1;

USE master;
GO

IF EXISTS (SELECT name FROM sys.databases WHERE name = N'QuanLyKhachSanMiLoNg')
BEGIN
    ALTER DATABASE QuanLyKhachSanMiLoNg SET SINGLE_USER WITH ROLLBACK IMMEDIATE;
    DROP DATABASE QuanLyKhachSanMiLoNg;
END
GO