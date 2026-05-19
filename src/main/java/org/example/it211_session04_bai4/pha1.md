Sai HTTP Method (@PostMapping thay vì @PutMapping):

Trong kiến trúc REST, POST được sử dụng để tạo mới tài nguyên (server tự định đoạt ID).

Để "cập nhật toàn bộ thông tin" của một tài nguyên đã biết rõ ID, phương thức chuẩn xác bắt buộc phải là PUT. Việc dùng POST với đường dẫn chứa tham số ID (/products/{productId}) là sai quy chuẩn.

Kiểu trả về thiếu linh hoạt để xử lý lỗi:

Phương thức khai báo trả về trực tiếp đối tượng Product.

Theo yêu cầu nghiệp vụ: "Nếu productId không tồn tại... trả về thông báo lỗi phù hợp". Nếu hàm chỉ trả về Product, bạn rất khó để trả về một chuỗi thông báo lỗi (String) hoặc một mã HTTP Status 404 (Not Found) một cách tự nhiên. Để linh hoạt, nên sử dụng ResponseEntity<?> (cho phép trả về object hợp lệ kèm mã 200, hoặc chuỗi báo lỗi kèm mã 400/404).