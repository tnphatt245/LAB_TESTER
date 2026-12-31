# LAB_TESTER - Kiểm thử phần mềm (SOF304)

Repository lưu trữ các bài thực hành và báo cáo môn **Kiểm thử phần mềm (SOF304)**.

## Thông tin sinh viên
- **Họ và tên:** Lê Trần Tấn Phát
- **MSSV:** 1250080137
- **Lớp:** 12_ĐH_CNPM2

---

## Cấu trúc thư mục

```text
LAB_TESTER/
├── Lab01_JUnit/                            # Dự án Maven bài tập cơ bản & mở rộng
│   ├── pom.xml
│   └── src/
│       ├── main/java/fpoly/
│       │   ├── App.java                    # Hàm kiểm tra số chẵn (isEvenNumber)
│       │   └── MathUtils.java              # Hàm kiểm tra số nguyên tố & tìm số lớn nhất
│       └── test/java/fpoly/
│           ├── TestJUnit.java              # Kiểm thử môi trường JUnit 5 cơ bản
│           ├── AppTest.java                # Kiểm thử App với @ParameterizedTest & @ValueSource
│           └── MathUtilsTest.java          # 15 test cases kiểm thử MathUtils
│
├── Lab01_ThucHanh/                         # Dự án Maven thực hành (TH1 - TH3)
│   ├── pom.xml
│   └── src/
│       ├── main/java/fpoly/
│       │   ├── MayTinh.java                # Các phép toán cơ bản (cộng, trừ, nhân, kiểm tra số dương)
│       │   └── ChuoiTienIch.java           # Xử lý chuỗi (đảo ngược, đối xứng, đếm nguyên âm)
│       └── test/java/fpoly/
│           ├── MayTinhTest.java            # TH1: Kiểm thử bằng @Test (4 test cases)
│           ├── MayTinhCsvTest.java         # TH2: Kiểm thử bằng @CsvSource (5 test cases)
│           └── ChuoiTienIchTest.java       # TH3: Kiểm thử xử lý chuỗi (9 test cases)
│
├── 12250080137_LeTranTanPhat_Lab01.docx    # Báo cáo kết quả kiểm thử Lab 01
├── .gitignore                              # Bỏ qua thư mục target/ khi đẩy lên Git
└── README.md
```

---

## Công nghệ sử dụng
- **Ngôn ngữ:** Java (JDK 25)
- **IDE:** Apache NetBeans 25
- **Quản lý dự án & build:** Apache Maven
- **Framework kiểm thử:** JUnit 5 (Jupiter)
  - Áp dụng mô hình **AAA (Arrange - Act - Assert)**
  - Các Annotation: `@Test`, `@ParameterizedTest`, `@ValueSource`, `@CsvSource`

---

## Kết quả kiểm thử Lab 01

| Dự án | Lớp kiểm thử | Số lượng Test | Trạng thái |
| :--- | :--- | :---: | :---: |
| `Lab01_JUnit` | `TestJUnit`, `AppTest`, `MathUtilsTest` | 18 | PASS |
| `Lab01_ThucHanh` | `MayTinhTest`, `MayTinhCsvTest`, `ChuoiTienIchTest` | 18 | PASS |

---

## Hướng dẫn chạy kiểm thử

### Cách 1: Chạy trực tiếp trên Apache NetBeans
1. Mở NetBeans và chọn **File → Open Project...** để mở `Lab01_JUnit` hoặc `Lab01_ThucHanh`.
2. Chuột phải vào tên dự án → chọn **Test** (hoặc nhấn tổ hợp phím **`Alt + F6`**).
3. Xem kết quả chi tiết tại cửa sổ **Output** hoặc **Test Results**.

### Cách 2: Chạy bằng dòng lệnh (Maven)
Mở Terminal tại thư mục của từng dự án (`Lab01_JUnit` hoặc `Lab01_ThucHanh`) và chạy:

```bash
mvn test
```