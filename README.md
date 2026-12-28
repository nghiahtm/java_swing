# Quản lý sách (Java Swing + MySQL)

Ứng dụng desktop quản lý danh mục sách viết bằng Java Swing và MySQL.

## Yêu cầu
- JDK 11 trở lên
- Maven 3.x
- MySQL 8.x

## Cài đặt cơ sở dữ liệu
1. Tạo database `book_store` (charset `utf8mb4`, collation `utf8mb4_0900_ai_ci`).
2. Import các file trong thư mục `db_book_management/` theo thứ tự:
   1. `book_store_authors.sql`
   2. `book_store_genres.sql`
   3. `book_store_publishers.sql`
   4. `book_store_books.sql`
   5. `book_store_images.sql`
   6. `book_store_users.sql`
   7. `book_store_routines.sql`
3. Chỉnh thông tin kết nối (`user`, `password`, `localhost`) trong `src/main/java/org/example/common/constants/ConnectorConstants.java` cho đúng với máy của bạn.

## Chạy và đóng gói ứng dụng
Chạy trực tiếp bằng Maven:
```bash
mvn compile exec:java
```

Đóng gói ra file `.jar` chạy độc lập:
```bash
mvn clean package
java -jar target/book_store-1.0-SNAPSHOT.jar
```

## Chức năng chính
- Đăng nhập và phân quyền (`ADMIN` / `USER`).
- Quản lý Sách (ISBN, tên, tác giả, thể loại, nhà xuất bản, năm xuất bản, số lượng, giá bán, mô tả).
- Tìm kiếm và lọc nâng cao theo từ khoá (tên/ISBN), thể loại, nhà xuất bản và khoảng giá.
- Quản lý Tác giả, Thể loại, Nhà xuất bản và Tài khoản (dành cho Admin).
- Xuất danh sách sách đang hiển thị ra file Excel (`.csv` UTF-8 có BOM).
- Thanh Menu với các phím tắt (`Ctrl+F`, `F5`, `Ctrl+E`, `Ctrl+L`, `Ctrl+Q`, `Ctrl+1..4`).

## Tài khoản mặc định
| Tên đăng nhập | Mật khẩu | Vai trò | Quyền hạn |
|---|---|---|---|
| `admin` | `admin123` | Quản trị viên | Thêm/sửa/xoá sách; quản lý Tác giả, Thể loại, Nhà xuất bản, Tài khoản; xuất Excel |
| `user` | `user123` | Nhân viên | Xem danh sách, lọc/tìm kiếm sách, xuất Excel |
