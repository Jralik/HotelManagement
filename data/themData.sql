USE QuanLyKhachSanMiLoNg;

-- Chèn dữ liệu vào TaiKhoan
INSERT INTO TaiKhoan (idTaiKhoan, tenTaiKhoan, matKhau, ngayTao) VALUES
('QL0001', 'admin1', 'Abc12345', '2025-03-31 10:05:00'),
('LT0002', 'nv_lethanh', 'le123abc', '2025-03-31 10:06:00'),
('QL0003', 'manager01', 'Mng67890', '2025-03-31 10:07:00'),
('LT0004', 'nv_nguyenvan', 'nvnv2025', '2025-03-31 10:08:00');

-- Chèn dữ liệu vào KhachHang
INSERT INTO KhachHang (maKhachHang, tenKhachHang, diaChi, soDienThoai, soCMND_Visa) VALUES
('KH000001', N'Nguyễn Văn An', N'123 Lê Lợi, Q.1, TP.HCM', '0912345678', '025123456789'),
('KH000002', N'Lê Thị Bích', N'456 Trần Hưng Đạo, Đà Nẵng', '0387654321', '079987654321'),
('KH000003', N'Trần Quốc Cường', N'789 Nguyễn Huệ, Huế', '0701234567', 'AA123456'),
('KH000004', N'Phạm Hồng Diễm', N'12 Hoàng Diệu, Nha Trang', '0855554321', 'DN987654'),
('KH000005', N'Đỗ Thanh Hải', N'88 Lý Thường Kiệt, Hà Nội', '0967890123', '026111222333');

-- Chèn dữ liệu vào NhanVien
INSERT INTO NhanVien (maNhanVien, tenNhanVien, loaiNhanVien, ngayVaoLam, taiKhoan, sdt, email, trangThai) VALUES 
('QL2501', N'Nguyễn Văn Nguyên', N'QL', '2025-01-15 08:00:00', 'QL0001', '0381234567', 'nguyenvn@gmail.com', N'Đang làm'),
('LT2502', N'Đỗ Hoàng Minh', N'LT', '2025-02-01 08:00:00', 'LT0002', '0912345678', 'dohoangminh@gmail.com', N'Đang làm'),
('LT2503', N'Huynh Khanh Lợi', N'LT', '2025-03-01 08:00:00', 'QL0003', '0709876543', 'huynhkl@gmail.com', N'Đang làm'),
('LT2504', N'Đỗ Văn Minh', N'LT', '2025-04-01 08:00:00', 'LT0004', '0938765432', 'dovanminh@gmail.com', N'Đang làm');

-- Chèn dữ liệu vào CaLam (chỉ một ca mở)
INSERT INTO CaLam (maCaLam, nhanVien, trangThai, tienQuy, thoiGianMo, thoiGianKet) VALUES 
('CL000001', 'QL2501', N'Đã đóng', 500000, '2025-04-10 08:00:00', '2025-04-10 16:00:00'),
('CL000002', 'LT2502', N'Đã đóng', 300000, '2025-04-10 16:00:00', '2025-04-11 00:00:00'),
('CL000003', 'LT2503', N'Đã đóng', 200000, '2025-04-11 00:00:00', '2025-04-11 08:00:00'),
('CL000004', 'LT2504', N'Đang mở', 250000, '2025-04-11 08:00:00', '2025-04-11 16:00:00');

-- Chèn dữ liệu vào LoaiPhong
INSERT INTO LoaiPhong (maLoaiPhong, tenLoaiPhong, moTa, giaPhong, soNguoiO) VALUES 
('SP001', N'Tiêu Chuẩn 1 người', N'Phòng tiện nghi, 1 giường đơn (TC1)', 300000, 1),
('SP002', N'Tiêu Chuẩn 2 người', N'Phòng tiện nghi, 2 giường đơn (TC2)', 500000, 2),
('SP003', N'Tiêu Chuẩn 4 người', N'Phòng tiện nghi, 1 giường đôi (TC3)', 800000, 4),
('SR001', N'Cao Cấp 1 người', N'Phòng hiện đại, 1 giường đơn (CC1)', 600000, 1),
('SR002', N'Cao Cấp 2 người', N'Phòng hiện đại, 2 giường đơn (CC2)', 900000, 2),
('SR003', N'Cao Cấp 4 người', N'Phòng hiện đại, 1 giường đôi (CC3)', 1200000, 4),
('DR001', N'Hạng Sang King', N'Phòng sang trọng, 1 giường King (PS1)', 2000000, 2),
('DR002', N'Hạng Sang Queen', N'Phòng sang trọng, 1 giường Queen (PS2)', 1800000, 2),
('PS001', N'Thượng Hạng', N'Phòng VIP, 1 giường cao thượng hạng (TH)', 3000000, 3);

-- Chèn dữ liệu vào Phong
INSERT INTO Phong (maPhong, tenPhong, loaiPhong, soTang, trangThai) VALUES 
-- Tầng 1: 20 phòng
-- 20 phòng Tiêu Chuẩn (Standard Rooms)
('P001', N'Phòng 101', 'SP001', 1, N'Trống'),
('P002', N'Phòng 102', 'SP001', 1, N'Trống'),
('P003', N'Phòng 103', 'SP001', 1, N'Trống'),
('P004', N'Phòng 104', 'SP001', 1, N'Trống'),
('P005', N'Phòng 105', 'SP001', 1, N'Trống'),
('P006', N'Phòng 106', 'SP001', 1, N'Trống'),
('P007', N'Phòng 107', 'SP001', 1, N'Trống'),
('P008', N'Phòng 108', 'SP001', 1, N'Trống'),
('P009', N'Phòng 109', 'SP001', 1, N'Trống'),
('P010', N'Phòng 110', 'SP001', 1, N'Trống'),
('P011', N'Phòng 111', 'SP001', 1, N'Trống'),
('P012', N'Phòng 112', 'SP001', 1, N'Trống'),

-- Tầng 2: 20 phòng
-- 10 phòng Tiêu Chuẩn (Standard Rooms)
('P013', N'Phòng 201', 'SP001', 2, N'Trống'),
('P014', N'Phòng 202', 'SP001', 2, N'Trống'),
('P015', N'Phòng 203', 'SP001', 2, N'Trống'),
('P016', N'Phòng 204', 'SP001', 2, N'Trống'),
('P017', N'Phòng 205', 'SP001', 2, N'Trống'),
('P018', N'Phòng 206', 'SP001', 2, N'Trống'),
('P019', N'Phòng 207', 'SP001', 2, N'Trống'),
('P020', N'Phòng 208', 'SP001', 2, N'Trống'),
('P021', N'Phòng 209', 'SP001', 2, N'Trống'),
('P022', N'Phòng 210', 'SP001', 2, N'Trống'),
-- 10 phòng Cao Cấp (Superior Rooms)
('P023', N'Phòng 211', 'SR001', 2, N'Trống'),
('P024', N'Phòng 212', 'SR001', 2, N'Trống'),
('P025', N'Phòng 213', 'SR001', 2, N'Trống'),
('P026', N'Phòng 214', 'SR001', 2, N'Trống'),
('P027', N'Phòng 215', 'SR002', 2, N'Trống'),
('P028', N'Phòng 216', 'SR002', 2, N'Trống'),
('P029', N'Phòng 217', 'SR002', 2, N'Trống'),
('P030', N'Phòng 218', 'SR002', 2, N'Trống'),
-- 4 phòng Hạng Sang (Deluxe Rooms)
('P031', N'Phòng 219', 'DR001', 2, N'Trống'),
('P032', N'Phòng 220', 'DR001', 2, N'Trống'),

-- Tầng 3: 10 phòng
-- 4 phòng Cao Cấp (Superior Rooms)
('P033', N'Phòng 301', 'SR001', 3, N'Trống'),
('P034', N'Phòng 302', 'SR001', 3, N'Trống'),
('P035', N'Phòng 303', 'SR002', 3, N'Trống'),
('P036', N'Phòng 304', 'SR002', 3, N'Trống'),
-- 4 phòng Hạng Sang (Deluxe Rooms)
('P037', N'Phòng 305', 'DR001', 3, N'Trống'),
('P038', N'Phòng 306', 'DR001', 3, N'Trống'),
('P039', N'Phòng 307', 'DR002', 3, N'Trống'),
('P040', N'Phòng 308', 'DR002', 3, N'Trống'),
-- 2 phòng Thượng Hạng (Premium Rooms)
('P041', N'Phòng 309', 'PS001', 3, N'Trống'),
('P042', N'Phòng 310', 'PS001', 3, N'Trống'),

-- Tầng 4: 10 phòng
-- 3 phòng Thượng Hạng (Premium Rooms)
('P043', N'Phòng 401', 'PS001', 4, N'Trống'),
('P044', N'Phòng 402', 'PS001', 4, N'Trống'),
('P045', N'Phòng 403', 'PS001', 4, N'Trống'),
-- 2 phòng Cao Cấp (Superior Rooms)
('P046', N'Phòng 404', 'SR001', 4, N'Trống'),
('P047', N'Phòng 405', 'SR001', 4, N'Trống'),
-- 3 phòng Hạng Sang (Deluxe Rooms)
('P048', N'Phòng 406', 'DR001', 4, N'Trống'),
('P049', N'Phòng 407', 'DR002', 4, N'Trống'),
('P050', N'Phòng 408', 'DR002', 4, N'Trống');


-- Chèn dữ liệu vào PhieuDatPhong
INSERT INTO PhieuDatPhong (maPhieuDatPhong, nhanVien, khachHang, ngayDat, trangThai, tongSoNguoiO) VALUES 
('SP000001', 'LT2502', 'KH000001', '2025-04-11 10:00:00', '0', 2);

-- Chèn dữ liệu vào ComBoDichVu
INSERT INTO ComBoDichVu (maCombo, tenCombo, moTa, giaTien, trangThai) VALUES 
('CB000001', N'Combo Ăn Uống', N'Bữa sáng buffet và nước uống miễn phí', 200000, N'Đang áp dụng'),
('CB000002', N'Combo Thư Giãn', N'Massage 60 phút và trà thảo mộc', 500000, N'Đang áp dụng'),
('CB000003', N'Combo Tham Quan', N'Tour du lịch 1 ngày quanh thành phố', 1000000, N'Đang áp dụng');

-- Chèn dữ liệu vào DichVu
INSERT INTO DichVu (maDichVu, tenDichVu, giaDichVu, moTa, comboDichVu, trangThai) VALUES 
('DV001', N'Bữa sáng buffet', 100000, N'Bữa sáng đa dạng món ăn', 'CB000001', N'Đang cung cấp'),
('DV002', N'Massage thư giãn', 300000, N'Massage toàn thân 60 phút', 'CB000002', N'Đang cung cấp'),
('DV003', N'Tour thành phố', 700000, N'Hướng dẫn viên và xe đưa đón', 'CB000003', N'Đang cung cấp'),
('DV004', N'Giặt là', 50000, N'Giặt và ủi quần áo nhanh', NULL, N'Đang cung cấp'),
('DV005', N'Đưa đón sân bay', 200000, N'Xe riêng từ sân bay đến khách sạn', NULL, N'Đang cung cấp'),
('DV006', N'Thuê xe máy', 150000, N'Xe máy cho 1 ngày', NULL, N'Đang cung cấp');

-- Chèn dữ liệu vào ChiTietPhieuDatPhong
INSERT INTO ChiTietPhieuDatPhong (phieuDatPhong, phong, ngayDen, ngayDi, nguoiO, tienDatCoc, moTa) VALUES
('SP000001', 'P003', '2025-04-11 14:00:00', '2025-04-12 12:00:00', 2, 200000, N'Phòng Tiêu Chuẩn 2 người');


-- Chèn dữ liệu vào KhuyenMai
INSERT INTO KhuyenMai (maKhuyenMai, tenKhuyenMai, trangThai, giamGia) VALUES 
('KM000001', N'Ưu đãi mùa hè', '1', 20),
('KM000002', N'Khuyến mãi Tết', '0', 50),
('KM000003', N'Giảm giá cuối tuần', '0', 10);

-- Chèn dữ liệu vào HoaDonHoanTien
INSERT INTO HoaDonHoanTien (maHDHT, nhanVien, ngayHuyPhong, tienHoanTra, phieuDatPhong) 
VALUES 
('HT110000012502001', 'LT2502', '2025-04-11 11:00:00', 200000, 'SP000001');

-- Chèn dữ liệu vào ChiTietDichVu
INSERT INTO ChiTietDichVu (dichVu, phieuDatPhong, phong, soLuong, ngayHetHan) VALUES
('DV004', 'SP000001', 'P003', 1, '2025-04-12 12:00:00');

-- Chèn dữ liệu vào HoaDon
INSERT INTO HoaDon (maHD, ngayLapHoaDon, thueVAT, thueDichVu, nhanVien, khachHang, phieuDatPhong, phong, khuyenMai, thanhTien, trangThai, dichVu) VALUES 
('HD110000012502001', '2025-04-11 12:00:00', 10.0, 5.0, 'LT2502', 'KH000001', 'SP000001', 'P003', 'KM000001', 606000, N'Đã thanh toán', 'DV004');

-- Chèn dữ liệu vào PhuThu
INSERT INTO PhuThu (maPhuThu, tenPhuThu, tienPhuThu, hoaDon) VALUES
('PT000001', N'Thêm giờ trả phòng', 100000, 'HD110000012502001');