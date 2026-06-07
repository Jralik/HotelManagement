# 🏨 MiloNg Hotel - Hệ Thống Quản Lý Khách Sạn

Ứng dụng quản lý khách sạn chuyên nghiệp được xây dựng trên nền tảng **Java Swing (Desktop Application)** kết hợp với cơ sở dữ liệu **Microsoft SQL Server**. Đây là dự án môn học môn **Phát Triển Ứng Dụng** nhằm giải quyết các bài toán nghiệp vụ thực tế của một khách sạn, từ khâu quản lý phòng, đặt phòng, dịch vụ, nhân sự, ca làm việc cho đến kế toán hóa đơn và báo cáo thống kê doanh thu.

---

## 🚀 Các Tính Năng Chính

Hệ thống phân quyền rõ ràng giữa hai vai trò: **Quản lý (QL)** và **Lễ tân (LT)**.

### 🔐 1. Đăng Nhập & Bảo Mật
* Màn hình chào tải dữ liệu (`LoadDataScreen`) với hiệu ứng thanh tiến trình mượt mà.
* Màn hình Đăng nhập (`DangNhap`) hỗ trợ ẩn/hiện mật khẩu trực quan.
* Chức năng **Khôi phục tài khoản** qua mã xác nhận gửi tới Email của nhân viên sử dụng thư viện JavaMail API.

### 📅 2. Quản Lý Ca Làm Việc (Mở ca - Kết ca)
* Nhân viên bắt buộc phải mở ca làm việc (`MoCa`) đầu ngày và khai báo tiền quỹ ban đầu trong két sắt.
* Kết thúc ca (`KetCa`) ghi nhận doanh thu trong ca, đối chiếu số tiền thực tế và bàn giao ca.

### 🛌 3. Quản Lý Đặt Phòng & Lưu Trú
* **Tìm kiếm phòng nhanh**: Bộ lọc theo loại phòng (Tiêu chuẩn, Cao cấp, Thượng hạng), số tầng, trạng thái và giá cả.
* **Đặt phòng (`DatPhong`)**: Đặt phòng trước cho khách lẻ hoặc đoàn khách, ghi nhận tiền đặt cọc.
* **Quản lý lưu trú (`QuanLyLuuTru`)**:
  * Nhận phòng nhanh (Check-in).
  * Hỗ trợ đổi phòng (`DoiPhong`) và gia hạn phòng (`GiaHanPhong`).
  * Trả phòng (Check-out) và tính phụ thu tự động (phụ thu thêm giờ, thêm người).

### 🍽️ 4. Quản Lý Dịch Vụ & Combo Tiện Ích
* Cung cấp các dịch vụ đơn lẻ (giặt là, đưa đón sân bay, thuê xe máy) và các gói combo ưu đãi (buffet ăn uống, massage thư giãn, tour tham quan).
* Cho phép đăng ký dịch vụ/combo trực tiếp vào phòng đang lưu trú.

### 👥 5. Quản Lý Khách Hàng & Nhân Sự
* Quản lý hồ sơ khách hàng: Thông tin cá nhân, Số điện thoại, CMND/Visa.
* Quản lý nhân viên: Thông tin liên hệ, trạng thái làm việc (Đang làm/Đã nghỉ), phân quyền tài khoản tương ứng.

### 🧾 6. Hóa Đơn & Chương Trình Khuyến Mãi
* Quản lý các chương trình khuyến mãi giảm giá tự động theo điều kiện hóa đơn.
* Xuất hóa đơn thanh toán (`HoaDon`) chi tiết: Tiền phòng, tiền dịch vụ, phụ thu, thuế VAT, thuế dịch vụ, chiết khấu khuyến mãi.
* **Xuất hóa đơn PDF**: Tự động kết xuất hóa đơn thanh toán ra file PDF chuyên nghiệp thông qua thư viện OpenPDF/PDFBox.
* Hỗ trợ tạo hóa đơn hoàn tiền (`HoaDonHoanTien`) khi khách hàng hủy phòng đặt trước đúng quy định.

### 📈 7. Thống Kê & Báo Cáo Doanh Thu
* Vẽ biểu đồ doanh thu và tần suất sử dụng phòng theo ngày/tháng/năm trực quan sử dụng thư viện **XChart**.

---

## 🛠️ Công Nghệ & Thư Viện Sử Dụng

* **Ngôn ngữ**: Java (JDK 8 hoặc cao hơn)
* **Giao diện (UI)**: Java Swing, AWT (sử dụng các thành phần tùy biến nâng cao)
* **Cơ sở dữ liệu**: Microsoft SQL Server
* **Danh sách thư viện bổ trợ (`lib/`)**:
  * `sqljdbc42.jar`: Trình điều khiển kết nối cơ sở dữ liệu SQL Server.
  * `jcalendar-1.4.jar` & `LGoodDatePicker-11.2.1-executable-demo.jar`: Bộ chọn ngày/giờ thân thiện với người dùng.
  * `javax.mail.jar` & `activation-1.1.1.jar`: Hỗ trợ gửi Email khôi phục mật khẩu.
  * `openpdf-2.0.3.jar` & `pdfbox-app-3.0.5.jar`: Tạo và in hóa đơn/phiếu đặt phòng định dạng PDF.
  * `xchart-3.8.8.jar`: Thư viện vẽ biểu đồ phân tích doanh thu.

---

## 🗄️ Cấu Trúc Cơ Sở Dữ Liệu

Toàn bộ kịch bản thiết lập cơ sở dữ liệu nằm trong thư mục `data/`:
* `data/createtable.sql`: Tạo cơ sở dữ liệu `QuanLyKhachSanMiLoNg` cùng toàn bộ 17 bảng liên kết khóa ngoại chặt chẽ.
* `data/themData.sql`: Dữ liệu mẫu ban đầu để chạy thử ứng dụng (loại phòng, thông tin phòng, nhân viên, tài khoản, khách hàng, combo dịch vụ).

---

## ⚙️ Hướng Dẫn Cài Đặt & Chạy Ứng Dụng

### Bước 1: Cài đặt Cơ sở dữ liệu
1. Mở **SQL Server Management Studio (SSMS)**.
2. Chạy file script `data/createtable.sql` để khởi tạo database và các bảng.
3. Chạy tiếp file script `data/themData.sql` để nạp dữ liệu demo.

### Bước 2: Cấu hình kết nối Database
Mở file `src/connectDB/ConnectDB.java` và chỉnh sửa thông tin kết nối SQL Server của bạn (cổng, tên đăng nhập, mật khẩu):
```java
String url = "jdbc:sqlserver://localhost:1433;databaseName=QuanLyKhachSanMiLoNg";
String user = "sa"; // Tài khoản SQL Server của bạn
String password = "sapassword"; // Mật khẩu SQL Server của bạn
```

### Bước 3: Import dự án vào IDE
1. Mở IDE của bạn (Eclipse, IntelliJ IDEA hoặc NetBeans).
2. Import thư mục dự án `hms_java_group03`.
3. Thêm tất cả các file thư viện `.jar` trong thư mục `lib/` vào **Libraries / Java Build Path** của dự án.

### Bước 4: Khởi chạy ứng dụng
1. Tìm file `src/gui/DangNhap.java`.
2. Click chuột phải chọn **Run As -> Java Application**.

---

## 🔑 Tài Khoản Trải Nghiệm Demo

Bạn có thể sử dụng các tài khoản mẫu sau trong file `themData.sql` để đăng nhập hệ thống:

| Vai trò | Tên đăng nhập | Mật khẩu | Tên nhân viên |
| :--- | :--- | :--- | :--- |
| **Quản lý (Full quyền)** | `QLNguyen` | `QL0001` | Nguyễn Văn Nguyên |
| **Lễ tân (Giới hạn quyền)** | `LTNguyen` | `LT0001` | Đỗ Hoàng Minh |

*Lưu ý: Tài khoản Lễ tân chỉ được sử dụng các tính năng phục vụ trực tiếp tại quầy như Mở ca, Tìm kiếm, Đặt phòng, Quản lý khách hàng, Quản lý lưu trú.*
