# 🏆 Hướng Dẫn Dự Án: Candidate Management API (Nam Vương)

## 1. Tổng Quan Dự Án

Đây là một RESTful API xây dựng bằng **Spring Boot 3** + **Java 17** để quản lý hồ sơ thí sinh tham gia cuộc thi **Nam Vương**. API tuân thủ kiến trúc phân tầng chuẩn (Controller → Service → Repository) và tích hợp đầy đủ Bean Validation.

---

## 2. Cấu Trúc Thư Mục

```
src/main/java/com/namvuong/candidate/
│
├── controller/
│   └── CandidateController.java
│
├── dto/
│   ├── CandidateRequestDTO.java
│   └── CandidateResponseDTO.java
│
├── entity/
│   ├── Candidate.java
│   └── CandidateStatus.java
│
├── repository/
│   └── CandidateRepository.java
│
├── service/
│   ├── CandidateService.java
│   └── impl/
│       └── CandidateServiceImpl.java
│
└── NamVuongApplication.java
```

---

## 3. Mô Tả Các Trường Dữ Liệu (Entity Fields)

| Field | Kiểu | Bắt buộc | Mô tả |
|---|---|---|---|
| `id` | `Long` | Auto | Khóa chính, tự động sinh (IDENTITY strategy) |
| `fullName` | `String` | ✅ | Họ và tên đầy đủ của ứng viên |
| `dateOfBirth` | `LocalDate` | ✅ | Ngày sinh — dùng để tính tuổi chính xác, tránh lỗi năm nhuận |
| `hometown` | `String` | ✅ | Quê quán / Tỉnh thành đại diện |
| `nationality` | `String` | ✅ | Quốc tịch (mặc định: "Việt Nam") |
| `height` | `Double` | ✅ | Chiều cao tính bằng **cm** (giới hạn 140–220 cm) |
| `weight` | `Double` | ✅ | Cân nặng tính bằng **kg** (giới hạn 40–150 kg) |
| `chest` | `Integer` | ✅ | Số đo ngực (cm) |
| `waist` | `Integer` | ✅ | Số đo eo (cm) |
| `hips` | `Integer` | ✅ | Số đo hông (cm) |
| `occupation` | `String` | ✅ | Nghề nghiệp hiện tại |
| `education` | `String` | ❌ | Trình độ học vấn |
| `achievements` | `String` | ❌ | Danh hiệu / Giải thưởng đã đạt được |
| `biography` | `String` | ❌ | Tiểu sử / Giới thiệu bản thân (tối đa 2000 ký tự) |
| `avatarUrl` | `String` | ❌ | URL ảnh đại diện |
| `contestantNumber` | `String` | ✅ | Số báo danh (unique, ví dụ: "NV-001") |
| `status` | `Enum` | ✅ | Trạng thái: `ACTIVE` / `ELIMINATED` / `WINNER` |
| `createdAt` | `LocalDateTime` | Auto | Thời điểm tạo hồ sơ (tự động set) |
| `updatedAt` | `LocalDateTime` | Auto | Thời điểm cập nhật gần nhất (tự động set) |

---

## 4. Các Endpoint API

| Method | Endpoint | Mô tả |
|---|---|---|
| `GET` | `/api/candidates` | Lấy danh sách tất cả ứng viên |
| `GET` | `/api/candidates/{id}` | Lấy thông tin ứng viên theo ID |
| `POST` | `/api/candidates` | Tạo mới hồ sơ ứng viên |
| `PUT` | `/api/candidates/{id}` | Cập nhật thông tin ứng viên |
| `DELETE` | `/api/candidates/{id}` | Xóa hồ sơ ứng viên |

---

## 5. Cài Đặt & Chạy Dự Án

### 5.1. Yêu cầu

- Java 17+
- Maven 3.8+
- PostgreSQL hoặc MySQL (hoặc H2 cho development)

### 5.2. Cấu hình `application.properties`

```properties
# Server
server.port=8080

# Database (PostgreSQL ví dụ)
spring.datasource.url=jdbc:postgresql://localhost:5432/namvuong_db
spring.datasource.username=your_username
spring.datasource.password=your_password
spring.datasource.driver-class-name=org.postgresql.Driver

# JPA / Hibernate
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true
spring.jpa.database-platform=org.hibernate.dialect.PostgreSQLDialect

# Hoặc dùng H2 cho development nhanh:
# spring.datasource.url=jdbc:h2:mem:namvuong_db
# spring.datasource.driver-class-name=org.h2.Driver
# spring.jpa.database-platform=org.hibernate.dialect.H2Dialect
# spring.h2.console.enabled=true
```

### 5.3. Dependencies cần có trong `pom.xml`

```xml
<dependencies>
    <!-- Spring Boot Web -->
    <dependency>
        <groupId>org.springframework.boot</groupId>
        <artifactId>spring-boot-starter-web</artifactId>
    </dependency>

    <!-- Spring Data JPA -->
    <dependency>
        <groupId>org.springframework.boot</groupId>
        <artifactId>spring-boot-starter-data-jpa</artifactId>
    </dependency>

    <!-- Bean Validation -->
    <dependency>
        <groupId>org.springframework.boot</groupId>
        <artifactId>spring-boot-starter-validation</artifactId>
    </dependency>

    <!-- PostgreSQL Driver -->
    <dependency>
        <groupId>org.postgresql</groupId>
        <artifactId>postgresql</artifactId>
        <scope>runtime</scope>
    </dependency>

    <!-- H2 (Development) -->
    <dependency>
        <groupId>com.h2database</groupId>
        <artifactId>h2</artifactId>
        <scope>runtime</scope>
    </dependency>

    <!-- Lombok (tùy chọn, giảm boilerplate) -->
    <dependency>
        <groupId>org.projectlombok</groupId>
        <artifactId>lombok</artifactId>
        <optional>true</optional>
    </dependency>

    <!-- Spring Boot Test -->
    <dependency>
        <groupId>org.springframework.boot</groupId>
        <artifactId>spring-boot-starter-test</artifactId>
        <scope>test</scope>
    </dependency>
</dependencies>
```

### 5.4. Chạy ứng dụng

```bash
mvn spring-boot:run
```

---

## 6. Ví Dụ Request/Response

### POST /api/candidates — Tạo mới ứng viên

**Request Body:**
```json
{
  "fullName": "Nguyễn Văn Anh",
  "dateOfBirth": "1998-05-15",
  "hometown": "Hà Nội",
  "nationality": "Việt Nam",
  "height": 182.5,
  "weight": 75.0,
  "chest": 98,
  "waist": 78,
  "hips": 95,
  "occupation": "Người mẫu / Diễn viên",
  "education": "Đại học Kinh tế Quốc dân",
  "achievements": "Top 10 Người Mẫu Việt Nam 2023",
  "biography": "Sinh ra và lớn lên tại Hà Nội, Văn Anh luôn đam mê thời trang...",
  "avatarUrl": "https://example.com/avatar/nguyen-van-anh.jpg",
  "contestantNumber": "NV-001",
  "status": "ACTIVE"
}
```

**Response (201 Created):**
```json
{
  "id": 1,
  "fullName": "Nguyễn Văn Anh",
  "dateOfBirth": "1998-05-15",
  "hometown": "Hà Nội",
  "nationality": "Việt Nam",
  "height": 182.5,
  "weight": 75.0,
  "chest": 98,
  "waist": 78,
  "hips": 95,
  "occupation": "Người mẫu / Diễn viên",
  "education": "Đại học Kinh tế Quốc dân",
  "achievements": "Top 10 Người Mẫu Việt Nam 2023",
  "biography": "Sinh ra và lớn lên tại Hà Nội, Văn Anh luôn đam mê thời trang...",
  "avatarUrl": "https://example.com/avatar/nguyen-van-anh.jpg",
  "contestantNumber": "NV-001",
  "status": "ACTIVE",
  "createdAt": "2026-07-01T17:00:00",
  "updatedAt": "2026-07-01T17:00:00"
}
```

---

## 7. Luồng Xử Lý (Flow)

```
HTTP Request
    ↓
CandidateController  (nhận request, validate @RequestBody, trả HTTP response)
    ↓
CandidateService     (interface định nghĩa business logic)
    ↓
CandidateServiceImpl (triển khai logic, mapping DTO ↔ Entity)
    ↓
CandidateRepository  (giao tiếp với database qua JPA)
    ↓
Database (PostgreSQL / H2)
```

---

## 8. Xử Lý Lỗi

| Tình huống | HTTP Status | Mô tả |
|---|---|---|
| Tìm không thấy ID | `404 Not Found` | Ứng viên với ID không tồn tại |
| Validation thất bại | `400 Bad Request` | Dữ liệu đầu vào không hợp lệ |
| Lỗi server | `500 Internal Server Error` | Lỗi không xác định từ server |
| Tạo thành công | `201 Created` | Tạo mới thành công |
| Cập nhật thành công | `200 OK` | Cập nhật thành công |
| Xóa thành công | `204 No Content` | Xóa thành công |
