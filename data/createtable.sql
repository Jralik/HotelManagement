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
    maNhanVien VARCHAR(10),
    trangThai NVARCHAR(20),
    tienQuy FLOAT,
    thoiGianMo DATETIME,
    thoiGianKet DATETIME,
    FOREIGN KEY (maNhanVien) REFERENCES NhanVien(maNhanVien)
);

-- Bảng PhieuDatPhong
CREATE TABLE PhieuDatPhong (
    maPhieuDatPhong VARCHAR(10) PRIMARY KEY,
    nhanVien VARCHAR(10),
    khachHang VARCHAR(10),
    ngayDat DATETIME,
    trangThai NVARCHAR(20),
    soNguoiLon INT,
    soTreEm INT,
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
    tienDatCoc FLOAT,
    moTa NVARCHAR(200),
    PRIMARY KEY (phieuDatPhong, phong),
    FOREIGN KEY (phieuDatPhong) REFERENCES PhieuDatPhong(maPhieuDatPhong),
    FOREIGN KEY (phong) REFERENCES Phong(maPhong)
);

-- Bảng ComBoDichVu
CREATE TABLE ComBoDichVu (
    maCombo VARCHAR(10) PRIMARY KEY,
    tenCombo NVARCHAR(100) NOT NULL,
    moTa NVARCHAR(200) NOT NULL,
    giaTien FLOAT CHECK (giaTien > 0),
    trangThai BIT CHECK (trangThai IN (0, 1))
);

-- Bảng DichVu
CREATE TABLE DichVu (
    maDichVu VARCHAR(10) PRIMARY KEY,
    tenDichVu NVARCHAR(100),
    giaDichVu FLOAT,
    moTa NVARCHAR(200),
    trangThai BIT CHECK (trangThai IN (0, 1))
);

-- Bảng trung gian ComBo_ChiTiet: ánh xạ combo và dịch vụ
CREATE TABLE ComBo_DichVu (
    maCombo VARCHAR(10),
    maDichVu VARCHAR(10),
    soLuong INT DEFAULT 1 CHECK (soLuong > 0),
    PRIMARY KEY (maCombo, maDichVu),
    FOREIGN KEY (maCombo) REFERENCES ComBoDichVu(maCombo),
    FOREIGN KEY (maDichVu) REFERENCES DichVu(maDichVu)
);

-- Bảng ChiTietDichVu: dịch vụ đăng ký theo phiếu đặt phòng và phòng
CREATE TABLE ChiTietDichVu (
    dichVu VARCHAR(10),
    phieuDatPhong VARCHAR(10),
    phong VARCHAR(10),
    soLuong INT,
    ngayDat DATETIME,
    PRIMARY KEY (dichVu, phieuDatPhong, phong),
    FOREIGN KEY (dichVu) REFERENCES DichVu(maDichVu),
    FOREIGN KEY (phieuDatPhong, phong) REFERENCES ChiTietPhieuDatPhong(phieuDatPhong, phong)
);


CREATE TABLE ChiTietComBo (
    ComBoDichVu VARCHAR(10) ,
    phieuDatPhong VARCHAR(10) ,
    phong VARCHAR(10),
    soLuong INT,
    ngayDat DATETIME,
    PRIMARY KEY (ComBoDichVu, phieuDatPhong, phong),
    FOREIGN KEY (ComBoDichVu) REFERENCES ComBoDichVu(maCombo),
    FOREIGN KEY (phieuDatPhong, phong) REFERENCES ChiTietPhieuDatPhong(phieuDatPhong, phong)
);



-- Bảng KhuyenMai
CREATE TABLE KhuyenMai (
    maKhuyenMai VARCHAR(10) PRIMARY KEY,
    tenKhuyenMai NVARCHAR(100),
    giamGia FLOAT,
    trangThai NVARCHAR(20),
    moTa NVARCHAR(255)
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
    khuyenMai VARCHAR(10),
    thanhTien FLOAT,
    trangThai NVARCHAR(20),
    FOREIGN KEY (nhanVien) REFERENCES NhanVien(maNhanVien),
    FOREIGN KEY (khachHang) REFERENCES KhachHang(maKhachHang),
    FOREIGN KEY (phieuDatPhong) REFERENCES PhieuDatPhong(maPhieuDatPhong),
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

-- Sequence mã khuyến mãi (nếu cần tự tăng)
CREATE SEQUENCE Seq_KhuyenMai  
    AS INT  
    START WITH 1  
    INCREMENT BY 1;
