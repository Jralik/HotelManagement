USE QuanLyKhachSanMiLoNg;

-- Chèn dữ liệu vào TaiKhoan
INSERT INTO TaiKhoan (idTaiKhoan, tenTaiKhoan, matKhau, ngayTao) VALUES
('QL0001', '1', '1', '2025-03-31 10:05:00'),
('LT0001', 'nv', 'nv', '2025-03-31 10:06:00'),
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
('LT2501', N'Anh Long', N'LT', '2025-02-01 08:00:00', 'LT0001', '0912345600', 'LongAnh@gmail.com', N'Đã nghỉ'),
('LT2502', N'Đỗ Hoàng Minh', N'LT', '2025-02-01 08:00:00', 'LT0002', '0912345678', 'dminh6327@gmail.com', N'Đang làm'),
('LT2503', N'Huynh Khanh Lợi', N'LT', '2025-03-01 08:00:00', 'QL0003', '0709876543', 'huynhkl@gmail.com', N'Đang làm'),
('LT2504', N'Đỗ Văn Minh', N'LT', '2025-04-01 08:00:00', 'LT0004', '0938765432', 'dovanminh@gmail.com', N'Đang làm');

-- Chèn dữ liệu vào CaLam (chỉ một ca mở)
INSERT INTO CaLam (maCaLam, maNhanVien, trangThai, tienQuy, thoiGianMo, thoiGianKet) VALUES 
('CL000001', 'QL2501', N'Đã đóng', 500000, '2025-04-10 08:00:00', '2025-04-10 16:00:00');

-- Chèn dữ liệu vào LoaiPhong
INSERT INTO LoaiPhong (maLoaiPhong, tenLoaiPhong, moTa, giaPhong, soNguoiO) VALUES 
('SP001', N'Tiêu Chuẩn đơn', N'Phòng tiện nghi, 1 giường đơn, có thể có giường phụ (TC1)', 500000, 2),
('SP002', N'Tiêu Chuẩn đôi', N'Phòng tiện nghi, 2 giường đơn, có thể có giường phụ (TC2)', 600000, 3),
('SP003', N'Tiêu Chuẩn 2 đơn', N'Phòng tiện nghi, 1 giường đôi, có thể có giường phụ (TC3)', 650000, 3),
('SR001', N'Cao Cấp đơn', N'Phòng hiện đại, 1 giường đơn, có thể có giường phụ (CC1)', 750000, 2),
('SR002', N'Cao Cấp đôi', N'Phòng hiện đại, 2 giường đơn, có thể có giường phụ (CC2)', 900000, 3),
('SR003', N'Cao Cấp 2 đơn', N'Phòng hiện đại, 1 giường đôi, có thể có giường phụ (CC3)', 1000000, 3),
('DR001', N'Hạng Sang King', N'Phòng sang trọng giường King, có thể có giường phụ (PS1)', 1800000, 4),
('DR002', N'Hạng Sang Queen', N'Phòng sang trọng giường Queen, có thể có giường phụ (PS2)', 1600000, 4),
('PS001', N'Thượng Hạng', N'Phòng VIP, 1 giường cao thượng hạng, có thể có giường phụ (TH)', 2500000, 5);

-- Chèn dữ liệu vào Phong
INSERT INTO Phong (maPhong, tenPhong, loaiPhong, soTang, trangThai) VALUES 
-- Tầng 1: 20 phòng
-- 20 phòng Tiêu Chuẩn (Standard Rooms)
('P001', N'Phòng 101', 'SP001', 1, N'Đang hoạt động'),
('P002', N'Phòng 102', 'SP001', 1, N'Đang hoạt động'),
('P003', N'Phòng 103', 'SP001', 1, N'Đang hoạt động'),
('P004', N'Phòng 104', 'SP001', 1, N'Đang hoạt động'),
('P005', N'Phòng 105', 'SP001', 1, N'Đang hoạt động'),
('P006', N'Phòng 106', 'SP001', 1, N'Đang hoạt động'),
('P007', N'Phòng 107', 'SP001', 1, N'Đang hoạt động'),
('P008', N'Phòng 108', 'SP001', 1, N'Đang hoạt động'),
('P009', N'Phòng 109', 'SP001', 1, N'Đang hoạt động'),
('P010', N'Phòng 110', 'SP001', 1, N'Đang hoạt động'),
('P011', N'Phòng 111', 'SP002', 1, N'Đang hoạt động'),
('P012', N'Phòng 112', 'SP002', 1, N'Đang hoạt động'),
('P013', N'Phòng 113', 'SP002', 1, N'Đang hoạt động'),
('P014', N'Phòng 114', 'SP002', 1, N'Đang hoạt động'),
('P015', N'Phòng 115', 'SP002', 1, N'Đang hoạt động'),
('P016', N'Phòng 116', 'SP003', 1, N'Đang hoạt động'),
('P017', N'Phòng 117', 'SP003', 1, N'Đang hoạt động'),
('P018', N'Phòng 118', 'SP003', 1, N'Đang hoạt động'),
('P019', N'Phòng 119', 'SP003', 1, N'Đang hoạt động'),
('P020', N'Phòng 120', 'SP003', 1, N'Đang hoạt động'),

-- Tầng 2: 20 phòng
-- 10 phòng Tiêu Chuẩn (Standard Rooms)
('P021', N'Phòng 201', 'SP002', 2, N'Đang hoạt động'),
('P022', N'Phòng 202', 'SP002', 2, N'Đang hoạt động'),
('P023', N'Phòng 203', 'SP002', 2, N'Đang hoạt động'),
('P024', N'Phòng 204', 'SP002', 2, N'Đang hoạt động'),
('P025', N'Phòng 205', 'SP002', 2, N'Đang hoạt động'),
('P026', N'Phòng 206', 'SP003', 2, N'Đang hoạt động'),
('P027', N'Phòng 207', 'SP003', 2, N'Đang hoạt động'),
('P028', N'Phòng 208', 'SP003', 2, N'Đang hoạt động'),
('P029', N'Phòng 209', 'SP003', 2, N'Đang hoạt động'),
('P030', N'Phòng 210', 'SP003', 2, N'Đang hoạt động'),
-- 10 phòng Cao Cấp (Superior Rooms)
('P031', N'Phòng 211', 'SR001', 2, N'Đang hoạt động'),
('P032', N'Phòng 212', 'SR001', 2, N'Đang hoạt động'),
('P033', N'Phòng 213', 'SR001', 2, N'Đang hoạt động'),
('P034', N'Phòng 214', 'SR001', 2, N'Đang hoạt động'),
('P035', N'Phòng 215', 'SR001', 2, N'Đang hoạt động'),
('P036', N'Phòng 216', 'SR001', 2, N'Đang hoạt động'),
('P037', N'Phòng 217', 'SR002', 2, N'Đang hoạt động'),
('P038', N'Phòng 218', 'SR002', 2, N'Đang hoạt động'),
('P039', N'Phòng 219', 'DR001', 2, N'Đang hoạt động'),
('P040', N'Phòng 220', 'DR002', 2, N'Đang hoạt động'),

-- Tầng 3: 10 phòng
--8 phòng cao cấp 2 phòng hạng sang
('P041', N'Phòng 301', 'SR002', 3, N'Đang hoạt động'),
('P042', N'Phòng 302', 'SR002', 3, N'Đang hoạt động'),
('P043', N'Phòng 303', 'SR003', 3, N'Đang hoạt động'),
('P044', N'Phòng 304', 'SR003', 3, N'Đang hoạt động'),
('P045', N'Phòng 305', 'SR003', 3, N'Đang hoạt động'),
('P046', N'Phòng 306', 'SR003', 3, N'Đang hoạt động'),
('P047', N'Phòng 307', 'SR003', 3, N'Đang hoạt động'),
('P048', N'Phòng 308', 'SR003', 3, N'Đang hoạt động'),
('P049', N'Phòng 309', 'DR001', 3, N'Đang hoạt động'),
('P050', N'Phòng 310', 'DR002', 3, N'Đang hoạt động'),

-- Tầng 4: 10 phòng
--6 phòng hạng sang 2 phòng thượng hạng
('P051', N'Phòng 401', 'DR001', 4, N'Đang hoạt động'),
('P052', N'Phòng 402', 'DR001', 4, N'Đang hoạt động'),
('P053', N'Phòng 403', 'DR001', 4, N'Đang hoạt động'),
('P054', N'Phòng 404', 'DR002', 4, N'Đang hoạt động'),
('P055', N'Phòng 405', 'DR002', 4, N'Đang hoạt động'),
('P056', N'Phòng 406', 'DR002', 4, N'Đang hoạt động'),
('P057', N'Phòng 407', 'PS001', 4, N'Đang hoạt động'),
('P058', N'Phòng 408', 'PS001', 4, N'Đang hoạt động'),
('P059', N'Phòng 409', 'PS001', 4, N'Đang hoạt động'),
('P060', N'Phòng 410', 'PS001', 4, N'Đang hoạt động');


-- Chèn dữ liệu vào PhieuDatPhong
INSERT INTO PhieuDatPhong (maPhieuDatPhong, nhanVien, khachHang, ngayDat, trangThai, soNguoiLon, soTreEm) VALUES 
('SP000001', 'LT2502', 'KH000001', '2025-04-11 10:00:00', '2', 2, 1);

-- Chèn dữ liệu vào bảng ComBoDichVu
INSERT INTO ComBoDichVu (maCombo, tenCombo, moTa, giaTien, trangThai) 
VALUES 
('CB000001', N'Combo Ăn Uống', N'Bữa sáng buffet và nước uống miễn phí', 200000, 1),
('CB000002', N'Combo Thư Giãn', N'Massage 60 phút và trà thảo mộc', 500000, 1),
('CB000003', N'Combo Tham Quan', N'Tour du lịch 1 ngày quanh thành phố', 1000000, 1),
('CB000004', N'Combo Cũ', N'Dịch vụ không còn áp dụng', 300000, 0);

-- Chèn dữ liệu vào bảng DichVu
INSERT INTO DichVu (maDichVu, tenDichVu, giaDichVu, moTa, trangThai) 
VALUES 
('DV001', N'Bữa sáng buffet', 100000, N'Bữa sáng đa dạng món ăn', 1),
('DV002', N'Massage thư giãn', 300000, N'Massage toàn thân 60 phút', 1),
('DV003', N'Tour thành phố', 700000, N'Hướng dẫn viên và xe đưa đón', 1),
('DV004', N'Giặt là', 50000, N'Giặt và ủi quần áo nhanh', 1),
('DV005', N'Đưa đón sân bay', 200000, N'Xe riêng từ sân bay đến khách sạn', 1),
('DV006', N'Thuê xe máy', 150000, N'Xe máy cho 1 ngày', 1);

-- Chèn dữ liệu vào bảng ChiTietCombo
INSERT INTO ComBo_DichVu (maCombo, maDichVu, soLuong) 
VALUES 
('CB000001', 'DV001', 1),
('CB000001', 'DV004', 1),
('CB000002', 'DV002', 1),
('CB000002', 'DV005', 1),
('CB000003', 'DV003', 1),
('CB000003', 'DV006', 1),
('CB000004', 'DV004', 1);


-- Chèn dữ liệu vào ChiTietPhieuDatPhong
INSERT INTO ChiTietPhieuDatPhong (phieuDatPhong, phong, ngayDen, ngayDi, tienDatCoc, moTa) VALUES
('SP000001', 'P003', '2025-04-11 14:00:00', '2025-04-12 12:00:00', 200000, N'Phòng tiêu chuẩn đơn cho khách lẻ');


-- Chèn dữ liệu vào KhuyenMai
INSERT INTO KhuyenMai (maKhuyenMai, tenKhuyenMai, trangThai, giamGia, moTa) VALUES 
('KM000001', N'Ưu đãi mùa hè', N'Đang hoạt động', 20.00, N'Áp dụng cho tất cả dịch vụ từ tháng 6 đến tháng 8. Giảm 20% cho hóa đơn từ 1.000.000 VNĐ trở lên'),
('KM000002', N'Khuyến mãi Tết', N'Đang hoạt động', 50.00, N'Chương trình đặc biệt dịp Tết Nguyên Đán. Giảm 50% cho đặt phòng trước 30 ngày. Áp dụng từ 1/12 đến 31/1'),
('KM000003', N'Giảm giá cuối tuần', N'Ngừng hoạt động', 10.00, N'Ưu đãi 10% cho tất cả dịch vụ sử dụng từ thứ 6 đến chủ nhật hàng tuần. Không áp dụng cùng các khuyến mãi khác');

-- Chèn dữ liệu vào HoaDonHoanTien
INSERT INTO HoaDonHoanTien (maHDHT, nhanVien, ngayHuyPhong, tienHoanTra, phieuDatPhong) 
VALUES 
('HT110000012502001', 'LT2502', '2025-04-11 11:00:00', 200000, 'SP000001');

-- Chèn dữ liệu vào ChiTietDichVu
INSERT INTO ChiTietDichVu (dichVu, phieuDatPhong, phong, soLuong, ngayDat) VALUES
('DV004', 'SP000001', 'P003', 1, '2025-04-12 12:00:00');

-- Chèn dữ liệu vào ChiTietComBo
INSERT INTO ChiTietComBo (ComBoDichVu, phieuDatPhong, phong, soLuong, ngayDat) VALUES
('CB000003', 'SP000001', 'P003', 3, '2025-05-18 15:45:00');

-- Chèn dữ liệu vào HoaDon
INSERT INTO HoaDon (maHD, ngayLapHoaDon, thueVAT, thueDichVu, nhanVien, khachHang, phieuDatPhong, khuyenMai, thanhTien, trangThai) VALUES 
('HD110000012502001', '2025-04-11 12:00:00', 10.0, 5.0, 'LT2502', 'KH000001', 'SP000001', 'KM000001', 606000, N'1');

-- Chèn dữ liệu vào PhuThu
INSERT INTO PhuThu (maPhuThu, tenPhuThu, tienPhuThu, hoaDon) VALUES
('PT000001', N'Trẻ em ở cùng(1)', 100000, 'HD110000012502001');