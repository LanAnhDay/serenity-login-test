# Serenity BDD Login Automation Project

Dự án tự động hóa kiểm thử chức năng Đăng nhập cho trang web Học từ vựng đa ngôn ngữ(https://aaap-polyglot.vercel.app/).

## Công nghệ sử dụng
- Ngôn ngữ: Java 17
- Framework: Serenity BDD 4.0.30
- Testing Tool: Cucumber (Gherkin), JUnit 4
- Build Tool: Maven
- Driver Management: Selenium Manager (Tự động)

## Kịch bản kiểm thử (Scenarios)
1. Valid Login: Kiểm tra đăng nhập thành công và chuyển hướng đến trang khóa học.
2. Invalid Login: Kiểm tra các trường hợp lỗi (sai user, sai pass, để trống) và xác thực thông báo lỗi hiển thị.
3. User Journey: Điều hướng từ trang chủ -> Trang đăng nhập -> Thực hiện đăng nhập.

### 1. Yêu cầu hệ thống
- Java JDK 17 trở lên
- Maven 3.x
- Google Chrome (Phiên bản mới nhất)

### 2. Cài đặt
```bash
git clone https://github.com/LanAnhDay/serenity-login-automation
cd serenity-login-test
mvn clean install