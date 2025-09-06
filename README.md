# Quản Lý Tài Chính Cá Nhân - Ứng Dụng Java Swing

## 1. Mô tả dự án

Ứng dụng quản lý tài chính cá nhân, hỗ trợ:
- Quản lý thu nhập, chi tiêu, tiết kiệm, đầu tư, khoản vay
- Thống kê, báo cáo, biểu đồ trực quan
- Giao diện hiện đại, dễ sử dụng

---

## 2. Công nghệ & Công cụ sử dụng

- **Ngôn ngữ:** Java 17+ (khuyến nghị Java 23)
- **Build tool:** Maven
- **Giao diện:** Java Swing, FlatLaf
- **Biểu đồ:** JFreeChart
- **Date picker:** JCalendar
- **Database:** Oracle (mặc định)
- **Thư viện phụ trợ:** Apache Commons Lang, Commons IO, org.json

---

## 3. Cài đặt môi trường

### 3.1. Cài đặt Java & Maven

- Cài đặt Java JDK 17 trở lên ([Download](https://adoptium.net/))
- Cài đặt Maven ([Download](https://maven.apache.org/download.cgi))

Kiểm tra:
```bash
java -version
mvn -version
```

### 3.2. Cài đặt Database

- **Oracle:** Cài Oracle Database 21c hoặc tương đương, tạo user/schema phù hợp.
- **MySQL/MariaDB:** Có thể dùng cho mục đích backup/test.

**Cấu hình kết nối**: Sửa file `src/main/java/com/personal/finance/testproject/util/DatabaseConnection.java` cho đúng thông tin:
```java
private static final String URL = "jdbc:oracle:thin:@//localhost:1521/ORCL21PDB1";
private static final String USER = "TPUIT2";
private static final String PASSWORD = "54321";
```

### 3.3. Khởi tạo dữ liệu

- Chạy các script SQL trong `src/main/resources/sql/` nếu cần tạo bảng, view, dữ liệu mẫu.

---

## 4. Build & Chạy dự án

### 4.1. Build bằng Maven

```bash
mvn clean package
```

### 4.2. Chạy ứng dụng chính

```bash
mvn exec:java -Dexec.mainClass="com.personal.finance.testproject.Main"
```
Hoặc chạy file jar:
```bash
java -jar target/testproject-1.0-SNAPSHOT.jar
```

### 4.3. Đăng nhập & sử dụng

- Màn hình đăng nhập xuất hiện, nhập tài khoản đã có trong DB.
- Sau khi đăng nhập, sử dụng sidebar để truy cập các chức năng: Quản lý giao dịch, Thống kê, Báo cáo, Biểu đồ...

---

## 5. Các chức năng chính

- **Quản lý thu nhập, chi tiêu, tiết kiệm, đầu tư, khoản vay**
- **Thống kê, báo cáo tài chính theo tháng/quý/năm**
- **Biểu đồ trực quan (JFreeChart)**
- **Tìm kiếm, lọc, xuất dữ liệu**
- **Định dạng số tiền tự động theo phần nghìn (1.000.000)**

---

## 6. Xử lý lỗi thường gặp

- **Lỗi kết nối database:** Kiểm tra Oracle đã chạy, thông tin kết nối đúng.
- **Lỗi thiếu thư viện:** Đảm bảo đã chạy `mvn clean package` để tải đủ dependency.
- **Lỗi font, giao diện:** Đảm bảo Java hỗ trợ Unicode, FlatLaf đã được load.
- **Lỗi dữ liệu:** Kiểm tra dữ liệu mẫu đã insert, các bảng/view đã tạo đúng.

---

## 7. Một số lệnh hữu ích

- **Chạy test biểu đồ riêng:**  
  ```bash
  mvn exec:java -Dexec.mainClass="com.personal.finance.testproject.ChartTest"
  ```
- **Chạy test đơn giản:**  
  ```bash
  javac -cp ".;lib/*" src/main/java/com/personal/finance/testproject/SimpleChartTest.java
  java -cp ".;lib/*" com.personal.finance.testproject.SimpleChartTest
  ```

---

## 8. Tham khảo cấu trúc thư mục

```
src/
  main/
    java/com/personal/finance/testproject/
      ui/         # Giao diện người dùng
      dao/        # Data Access Object
      model/      # Đối tượng dữ liệu
      service/    # Xử lý nghiệp vụ
      util/       # Tiện ích, kết nối DB
      ChartTest.java, Main.java, ...
    resources/
      sql/        # Script khởi tạo DB
      icons/      # Icon giao diện
      ...
pom.xml          # Cấu hình Maven
```

---

## 9. Các phiên bản câp nhật
Phiên bản 1 : nộp ngày 11/06/2025
Phiên bản 2 : nộp ngày 14/06/2025
Các thay đổi chính : 
- Cập nhật định dạng hiển thị số phần nghìn, sửa lỗi làm tròn, làm tròn giá trị đến 2 chữ số thập phân sau dấu phẩy

- Bổ sung chức năng "thanh toán phí trả chậm" 
(Tài khoản demo dữ liệu phí trả chậm :
	Tên đăng nhập : user3
	Mật khẩu      : pass123 )

- Fix lỗi khi mua tài sản đầu tư bị update 2 lần ( đã bỏ đi các truy vấn update bị thừa trong code, chỉ xử lý bằng investment_units_trigger trong database )

--- cập nhật lần cuối 14/06/2025
---

