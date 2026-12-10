# SOF309 — Đề mẫu 2

Project này được tách riêng với lời giải Đề mẫu 1.

## Phần 1 — Đơn giá điện

- `DienService.tinhDonGia(int soKwh)` trả về 1.800 cho 0–50 kWh, 2.000 cho 51–100 kWh, 2.500 khi trên 100 kWh; số âm ném `IllegalArgumentException`.
- `DienServiceTest` có 6 test phân vùng tương đương và 10 test giá trị biên. Dữ liệu của hai nhóm không trùng nhau.

## Phần 2 — Sửa xe và validate

- `Xe` có đủ thuộc tính đề bài yêu cầu.
- `XeService.suaXe` chỉ cập nhật mã xe đã tồn tại và kiểm tra giá bán từ 100 đến 5000 triệu.
- `XeServiceTest` có 5 test phân vùng tương đương, 6 test biên (dữ liệu không trùng giữa hai kỹ thuật) và 1 test validate mã xe không tồn tại.

## Phần 3 — Selenium đăng ký và đăng nhập

`RegisterLoginAutomation` mở trang Practice Software Testing, tạo tài khoản mới rồi đăng nhập lại bằng tài khoản đó. Cần Chrome và biến môi trường `PST_EMAIL`, `PST_PASSWORD`; mỗi lần chạy hãy dùng email chưa đăng ký. Password cần ít nhất 8 ký tự, có chữ hoa, chữ thường, chữ số và ký tự đặc biệt. Selenium Manager tự tìm WebDriver phù hợp.

PowerShell:

```powershell
$env:PST_EMAIL = "email-moi@example.com"
$env:PST_PASSWORD = "StrongPass!2026"
mvn exec:java
```

Trong IntelliJ, import `pom.xml`, mở `RegisterLoginAutomation.java`, tạo Run Configuration cho lớp và đặt hai biến môi trường trên. Mỗi lần chạy hãy dùng email mới chưa đăng ký.

## Chạy unit test

```powershell
mvn test
```

Workflow GitHub Actions trong `.github/workflows/ci.yml` tự chạy `mvn test` khi push hoặc mở pull request.

