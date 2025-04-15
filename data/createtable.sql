-- Tạo cơ sở dữ liệu
CREATE DATABASE QuanLyKhachSanMiLoNg;
GO

USE QuanLyKhachSanMiLoNg;
GO

-- Bảng KhachHang
CREATE TABLE KhachHang (
    maKhachHang VARCHAR(10) PRIMARY KEY,
    tenKhachHang NVARCHAR(100),
    diaChi NVARCHAR(200),
    soDienThoai VARCHAR(15),
    soCMND_Visa VARCHAR(20)
);

-- Bảng TaiKhoan
CREATE TABLE TaiKhoan (
    idTaiKhoan VARCHAR(10) PRIMARY KEY,
    tenTaiKhoan VARCHAR(50),
    matKhau VARCHAR(100),
    ngayTao DATETIME
);

-- Bảng NhanVien
CREATE TABLE NhanVien (
    maNhanVien VARCHAR(10) PRIMARY KEY,
    tenNhanVien NVARCHAR(100),
    loaiNhanVien NVARCHAR(50),
    ngayVaoLam DATETIME,
    taiKhoan VARCHAR(10),
    sdt VARCHAR(15),
    email VARCHAR(100),
    trangThai NVARCHAR(20),
    FOREIGN KEY (taiKhoan) REFERENCES TaiKhoan(idTaiKhoan)
);

-- Bảng CaLam
CREATE TABLE CaLam (
    maCaLam VARCHAR(10) PRIMARY KEY,
    nhanVien VARCHAR(10),
    trangThai NVARCHAR(20),
    tienQuy FLOAT,
    thoiGianMo DATETIME,
    thoiGianKet DATETIME,
    FOREIGN KEY (nhanVien) REFERENCES NhanVien(maNhanVien)
);

-- Bảng PhieuDatPhong
CREATE TABLE PhieuDatPhong (
    maPhieuDatPhong VARCHAR(10) PRIMARY KEY,
    nhanVien VARCHAR(10),
    khachHang VARCHAR(10),
    ngayDat DATETIME,
    trangThai NVARCHAR(20),
    tongSoNguoiO INT,
    FOREIGN KEY (nhanVien) REFERENCES NhanVien(maNhanVien),
    FOREIGN KEY (khachHang) REFERENCES KhachHang(maKhachHang)
);

-- Bảng LoaiPhong
CREATE TABLE LoaiPhong (
    maLoaiPhong VARCHAR(10) PRIMARY KEY,
    tenLoaiPhong NVARCHAR(100),
    moTa NVARCHAR(200),
    giaPhong FLOAT,
    soNguoiO INT
);

-- Bảng Phong
CREATE TABLE Phong (
    maPhong VARCHAR(10) PRIMARY KEY,
    tenPhong NVARCHAR(50),
    loaiPhong VARCHAR(10),
    soTang INT,
    trangThai NVARCHAR(20),
    FOREIGN KEY (loaiPhong) REFERENCES LoaiPhong(maLoaiPhong)
);

-- Bảng ChiTietPhieuDatPhong
CREATE TABLE ChiTietPhieuDatPhong (
    phieuDatPhong VARCHAR(10),
    phong VARCHAR(10),
    ngayDen DATETIME,
    ngayDi DATETIME,
    nguoiO INT,
    tienDatCoc FLOAT,
    moTa NVARCHAR(200),
    PRIMARY KEY (phieuDatPhong, phong),
    FOREIGN KEY (phieuDatPhong) REFERENCES PhieuDatPhong(maPhieuDatPhong),
    FOREIGN KEY (phong) REFERENCES Phong(maPhong)
);

-- Bảng ComBoDichVu
CREATE TABLE ComBoDichVu (
    maCombo VARCHAR(10) PRIMARY KEY,
    tenCombo NVARCHAR(100),
    moTa NVARCHAR(200),
    giaTien FLOAT,
    trangThai NVARCHAR(20)
);

-- Bảng DichVu
CREATE TABLE DichVu (
    maDichVu VARCHAR(10) PRIMARY KEY,
    tenDichVu NVARCHAR(100),
    giaDichVu FLOAT,
    moTa NVARCHAR(200),
    comboDichVu VARCHAR(10),
    trangThai NVARCHAR(20),
    FOREIGN KEY (comboDichVu) REFERENCES ComBoDichVu(maCombo)
);

-- Bảng ChiTietDichVu
CREATE TABLE ChiTietDichVu (
    dichVu VARCHAR(10),
    phieuDatPhong VARCHAR(10),
    phong VARCHAR(10),
    soLuong INT,
    ngayHetHan DATETIME,
    PRIMARY KEY (dichVu, phieuDatPhong, phong),
    FOREIGN KEY (dichVu) REFERENCES DichVu(maDichVu),
    FOREIGN KEY (phieuDatPhong, phong) REFERENCES ChiTietPhieuDatPhong(phieuDatPhong, phong)
);

-- Bảng KhuyenMai
CREATE TABLE KhuyenMai (
    maKhuyenMai VARCHAR(10) PRIMARY KEY,
    giamGia FLOAT,
    trangThai NVARCHAR(20),
    tenKhuyenMai NVARCHAR(100)
);

-- Bảng HoaDon
CREATE TABLE HoaDon (
    maHD VARCHAR(20) PRIMARY KEY,
    ngayLapHoaDon DATETIME,
    thueVAT FLOAT,
    thueDichVu FLOAT,
    nhanVien VARCHAR(10),
    khachHang VARCHAR(10),
    phieuDatPhong VARCHAR(10),
    phong VARCHAR(10),
    khuyenMai VARCHAR(10),
    thanhTien FLOAT,
    trangThai NVARCHAR(20),
    dichVu VARCHAR(10),
    FOREIGN KEY (nhanVien) REFERENCES NhanVien(maNhanVien),
    FOREIGN KEY (khachHang) REFERENCES KhachHang(maKhachHang),
    FOREIGN KEY (phieuDatPhong, phong) REFERENCES ChiTietPhieuDatPhong(phieuDatPhong, phong),
    FOREIGN KEY (dichVu, phieuDatPhong, phong) REFERENCES ChiTietDichVu(dichVu, phieuDatPhong, phong),
    FOREIGN KEY (khuyenMai) REFERENCES KhuyenMai(maKhuyenMai)
);

-- Bảng HoaDonHoanTien
CREATE TABLE HoaDonHoanTien (
    maHDHT VARCHAR(20) PRIMARY KEY,
    nhanVien VARCHAR(10),
    ngayHuyPhong DATETIME,
    tienHoanTra FLOAT,
    phieuDatPhong VARCHAR(10),
    FOREIGN KEY (nhanVien) REFERENCES NhanVien(maNhanVien),
    FOREIGN KEY (phieuDatPhong) REFERENCES PhieuDatPhong(maPhieuDatPhong)
);

-- Bảng PhuThu
CREATE TABLE PhuThu (
    maPhuThu VARCHAR(10) PRIMARY KEY,
    tenPhuThu NVARCHAR(100),
    tienPhuThu FLOAT,
    hoaDon VARCHAR(20),
    FOREIGN KEY (hoaDon) REFERENCES HoaDon(maHD)
);

-- Sequence mã khuyến mãi (nếu cần auto tăng mã số)
CREATE SEQUENCE Seq_KhuyenMai  
    AS INT  
    START WITH 1  
    INCREMENT BY 1;
