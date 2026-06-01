# HRM Validation PostgreSQL Project

Project Spring Boot gộp 4 bài luyện tập:

1. Quản lý phòng ban với `@RequestBody`, `@Valid`, `@NotBlank`, `@Size`.
2. Chuẩn hóa phản hồi bằng `ApiResponse<T>` và xử lý lỗi toàn cục bằng `@RestControllerAdvice`.
3. Thêm nhân viên với `@Email`, `@Pattern`, `@Min` và quan hệ `@ManyToOne`.
4. Xử lý lỗi nghiệp vụ bằng `ResourceNotFoundException`, `DuplicateResourceException`, HTTP `404` và `409`.

## 1. Yêu cầu

- JDK 17 trở lên.
- PostgreSQL đang chạy.
- IntelliJ IDEA hoặc Maven.

## 2. Tạo database

Mở pgAdmin Query Tool và chạy:

```sql
CREATE DATABASE hrm_db;
```

Hoặc sử dụng file `postgresql-setup.sql` trong thư mục gốc.

## 3. Cấu hình PostgreSQL

Mở file:

```text
src/main/resources/application.properties
```

Mặc định project sử dụng:

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/hrm_db
spring.datasource.username=postgres
spring.datasource.password=123456
```

Nếu mật khẩu PostgreSQL của bạn khác `123456`, hãy sửa dòng password hoặc truyền biến môi trường `DB_PASSWORD`.

## 4. Chạy project

Trong IntelliJ, mở thư mục chứa `pom.xml`, chờ Maven tải dependency và chạy:

```text
src/main/java/com/example/hrm/HrmApplication.java
```

Khi chương trình chạy lần đầu, Hibernate tự tạo hai bảng:

```text
departments
employees
```

## 5. API tạo phòng ban

```http
POST http://localhost:8080/api/v1/departments
Content-Type: application/json
```

Body hợp lệ:

```json
{
  "name": "Phòng Nhân sự",
  "description": "Quản lý tuyển dụng và hồ sơ nhân viên"
}
```

Kết quả: HTTP `201 Created`.

## 6. API tạo nhân viên

Tạo phòng ban trước, sau đó sử dụng ID phòng ban vừa tạo:

```http
POST http://localhost:8080/api/v1/employees
Content-Type: application/json
```

Body hợp lệ:

```json
{
  "fullName": "Nguyễn Văn An",
  "email": "an@gmail.com",
  "phone": "0912345678",
  "salary": 8000000,
  "departmentId": 1
}
```

Kết quả: HTTP `201 Created`.

## 7. Các lỗi cần kiểm tra

### Validation: số điện thoại sai

```json
{
  "fullName": "Trần Văn Bình",
  "email": "binh@gmail.com",
  "phone": "12345",
  "salary": 9000000,
  "departmentId": 1
}
```

Kết quả: HTTP `400 Bad Request`.

### Nghiệp vụ: phòng ban không tồn tại

Gửi `departmentId = 999`.

Kết quả: HTTP `404 Not Found`, message `Phòng ban không tồn tại`.

### Nghiệp vụ: email bị trùng

Gửi lại một email đã lưu trước đó.

Kết quả: HTTP `409 Conflict`, message `Email đã được sử dụng`.

## 8. Test nhanh

File `requests.http` chứa sẵn các request mẫu. Nếu dùng IntelliJ IDEA Ultimate, bạn có thể chạy request trực tiếp. Nếu dùng IntelliJ Community, hãy sao chép JSON sang Postman.

## 9. Đưa project lên GitHub

Mở terminal tại đúng thư mục chứa `pom.xml`, sau đó chạy:

```bash
git init
git add .
git commit -m "Hoàn thành bài tập HRM validation"
git branch -M main
git remote add origin <URL_REPOSITORY_GITHUB_CUA_BAN>
git push -u origin main
```

File `.gitignore` đã được tạo sẵn để loại bỏ `.idea`, `target` và file môi trường cục bộ.
