# Lab 01: Unit Testing with JUnit 5

Bài thực hành **Lab 01** môn **Kiểm thử phần mềm (SOF304)** — thực hiện kiểm thử đơn vị (Unit Testing) bằng **JUnit 5** trên **Apache NetBeans** và **Maven**.

## Thông tin sinh viên

* **Họ và tên:** Lê Trần Tấn Phát
* **MSSV:** 1250080137
* **Lớp:** 12_ĐH_CNPM2

## Môi trường & Công nghệ

* **Ngôn ngữ:** Java (JDK 25)
* **IDE:** Apache NetBeans 25
* **Build tool:** Apache Maven
* **Framework:** JUnit 5 (Jupiter) — `@Test`, `@ParameterizedTest`, `@ValueSource`, `@CsvSource`
* **Assertions:** `assertEquals`, `assertTrue`, `assertFalse`

## Cấu trúc thư mục Lab 01

```text
Lab01/
├── Lab01_JUnit/                            # Bài tập cơ bản & mở rộng
│   ├── pom.xml
│   └── src/
│       ├── main/java/fpoly/
│       │   ├── App.java                    # isEvenNumber(int)
│       │   └── MathUtils.java              # isPrime(int), max(int, int, int)
│       └── test/java/fpoly/
│           ├── TestJUnit.java              # Kiểm thử môi trường JUnit 5
│           ├── AppTest.java                # Test App bằng @ValueSource
│           └── MathUtilsTest.java          # 15 test cases cho MathUtils
│
├── Lab01_ThucHanh/                         # Bài tập thực hành (TH1 - TH3)
│   ├── pom.xml
│   └── src/
│       ├── main/java/fpoly/
│       │   ├── MayTinh.java                # cong, tru, nhan, laSoDuong
│       │   └── ChuoiTienIch.java           # daoNguoc, laDoiXung, demNguyenAm
│       └── test/java/fpoly/
│           ├── MayTinhTest.java            # TH1: @Test (4 methods)
│           ├── MayTinhCsvTest.java         # TH2: @CsvSource (5 test cases)
│           └── ChuoiTienIchTest.java       # TH3: Xử lý chuỗi (9 test cases)
│
├── 12250080137_LeTranTanPhat_Lab01.docx    # Báo cáo kết quả Lab 01
└── README.md
```

## Tổng hợp kết quả kiểm thử

| Dự án | Lớp kiểm thử | Số lượng Test | Kết quả |
| :--- | :--- | :---: | :---: |
| `Lab01_JUnit` | `TestJUnit` | 1 | **PASS** |
| `Lab01_JUnit` | `AppTest` | 2 | **PASS** |
| `Lab01_JUnit` | `MathUtilsTest` | 15 | **PASS** |
| `Lab01_ThucHanh` | `MayTinhTest` | 4 | **PASS** |
| `Lab01_ThucHanh` | `MayTinhCsvTest` | 5 | **PASS** |
| `Lab01_ThucHanh` | `ChuoiTienIchTest` | 9 | **PASS** |
| **Tổng cộng** | **6 lớp kiểm thử** | **36** | **36 / 36 PASS (`BUILD SUCCESS`)** |

## Chi tiết nội dung thực hiện

### 1. Dự án `Lab01_JUnit` (18/18 test PASS)
* **`TestJUnit.java`**: Xác minh cấu hình Maven và JUnit 5 hoạt động ổn định.
* **`AppTest.java`**: Kiểm thử `isEvenNumber(int)` với `@ParameterizedTest` & `@ValueSource` (`2`, `4` trả về `true`; đã thử nghiệm ca FAIL với số lẻ `3` và ca bổ sung `0`, `-6`, sau đó khôi phục về `{2, 4}`).
* **`MathUtilsTest.java`**:
  * `isPrime(int)`: 5 giá trị `true` (`2, 3, 5, 13, 97`) và 5 giá trị `false` (`-5, 0, 1, 4, 100`).
  * `max(int, int, int)`: 5 bộ dữ liệu `@CsvSource` (`(1,2,3)→3`, `(9,2,3)→9`, `(1,8,3)→8`, `(-1,-2,-3)→-1`, `(5,5,5)→5`).

### 2. Dự án `Lab01_ThucHanh` (18/18 test PASS)
* **TH1 (`MayTinhTest.java`)**: Kiểm thử `cong(2, 3) = 5`, `tru(2, 3) = -1`, `nhan(7, 0) = 0`, và biên của `laSoDuong` (`10 → true`, `0 → false`, `-4 → false`).
* **TH2 (`MayTinhCsvTest.java`)**: Kiểm thử `cong(a, b)` với 5 bộ dữ liệu `@CsvSource`.
* **TH3 (`ChuoiTienIchTest.java`)**: Kiểm thử `daoNguoc("abc") → "cba"`, `laDoiXung` (`"aba"`, `"Level"`, `"radar"`, `"x"`) và `demNguyenAm` (`a, e, i, o, u, y`: `"java" → 2`, `"fpoly" → 2`, `"xyz" → 1`, `"bcd" → 0`).

## Hướng dẫn chạy kiểm thử

* **Trên NetBeans:** Mở dự án `Lab01_JUnit` hoặc `Lab01_ThucHanh` → nhấn **`Alt + F6`** (`Run → Test Project`).
* **Bằng Maven CLI:** Mở Terminal trong thư mục từng dự án và chạy:
  ```bash
  mvn test
  ```