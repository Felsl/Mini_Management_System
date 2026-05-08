========================================================================================

Mini Management System - Fullstack Setup Guide

========================================================================================
Ứng dụng quản lý người dùng, voucher và lịch sử sử dụng voucher.
Công nghệ sử dụng

- Frontend: React.js (Vite), React Router DOM v6, Axios, Tailwind CSS
- Backend: Spring Boot, Spring Data JPA, Spring Web.
- Database: MySQL.
  IDE khuyên dùng: IntelliJ IDEA (cho Backend), VS Code (cho Frontend).

========================================================================================

PHẦN 1: CẤU HÌNH DATABASE (MySQL)
Trước khi chạy Backend và Frontend, bạn cần chuẩn bị cơ sở dữ liệu.

1. Tạo Database
   Mở công cụ quản lý MySQL của bạn (DBeaver, Navicat, phpMyAdmin, hoặc MySQL WorkBench) và chạy câu lệnh SQL sau để tạo mới database:SQLCREATE DATABASE mini_management_system CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

2. Import file mini_management_system.sql vào database mini_management_system

========================================================================================

PHẦN 2: CHẠY BACKEND (Spring Boot với IntelliJ IDEA)

1. Mở dự án trong IntelliJ IDEA
   - Mở IntelliJ IDEA.Chọn Open (hoặc File > Open).
   - Tìm và chọn thư mục chứa dự án Backend (thư mục có chứa file pom.xml hoặc build.gradle).
   - Đợi vài phút để IntelliJ tải các thư viện (Dependencies) về máy (bạn sẽ thấy thanh tiến trình chạy ở góc dưới bên phải).

2. Cấu hình kết nối Database
   - Mở file src/main/resources/application.properties (hoặc application.yml) trong IntelliJ và cập nhật thông tin kết nối MySQL của bạn:Properties# Cấu hình kết nối MySQL
   - spring.datasource.url=jdbc:mysql://localhost:3306/mini_management_system?useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true
     spring.datasource.username=root

   # Thay đổi mật khẩu MySQL của bạn ở đây:

   spring.datasource.password=12345678

   # Cấu hình JPA / Hibernate

   spring.jpa.show-sql=true
   spring.jpa.hibernate.ddl-auto=update
   spring.jpa.properties.hibernate.dialect=org.hibernate.dialect.MySQLDialect

   # Chạy Backend tại cổng 8080

   server.port=8080

3. Build & Run dự án
   Tìm file chạy chính của dự án (thường nằm ở src/main/java/.../MiniManagementApplication.java).Click chuột phải vào file này hoặc click vào biểu tượng Nút Play màu xanh (Run 'MiniManagementApplication').
   Quan sát tab Run ở phía dưới màn hình.
   Nếu thấy dòng chữ Started MiniManagementApplication in ... seconds và không có lỗi đỏ, tức là Backend đã chạy thành công tại địa chỉ http://localhost:8080.

========================================================================================

PHẦN 3: CÀI ĐẶT & CHẠY FRONTEND (React)

1. Cài đặt dependenciesMở Terminal tại thư mục của project frontend:Bash
   cd fe\Mini_Management_System
   npm install

2. Chạy ứng dụng (Development)Bashnpm run dev
   Mở trình duyệt và truy cập: http://localhost:5173 hoặc http://localhost:5174 để bắt đầu trải nghiệm ứng dụng.

Cấu trúc thư mục Frontend (Tham khảo)Plaintextsrc/
├── components/ # Các component dùng chung (Navbar, Button, v.v.)
├── page/ # Thư mục chứa các trang nghiệp vụ chính
│ ├── user/ # Quản lý người dùng (UserPage.jsx)
│ ├── voucher/ # Quản lý voucher (VoucherPage.jsx)
│ └── voucher-usage/# Lịch sử sử dụng voucher (VoucherUsagePage.jsx)
├── api/ # Cấu hình Axios instance (api.js)
├── App.jsx # Cấu hình Router định tuyến các trang
└── main.jsx # File chạy chính của React
Các trang hiện có trong hệ thống

URL: /users,/vouchers,/voucher-usages
Mô tả: "Quản lý người dùng (Thêm, Xóa, Sửa, Xem danh sách)"Quản lý các chương trình khuyến mãi/voucher,"Xem lịch sử ai đã dùng voucher nào, vào lúc nào"
Component:UserPage,VoucherPage,VoucherUsagePage

URL: /users
Mô tả: Quản lý người dùng (Thêm, Xóa, Sửa, Xem danh sách)
Component: UserPage

URL: /vouchers
Mô tả: Quản lý các chương trình khuyến mãi/voucher
Component:VoucherPage

URL: /voucher-usages
Mô tả: Xem lịch sử ai đã dùng voucher nào, vào lúc nào
Component:VoucherUsagePage
