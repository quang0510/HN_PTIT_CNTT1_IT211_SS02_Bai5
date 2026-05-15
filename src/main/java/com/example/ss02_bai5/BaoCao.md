Phần 1: Phân tích logic - Thiết kế hệ thống 'Thần Đèn'
1. Thiết kế Endpoints và HTTP Methods
   Chúng ta sẽ thiết kế 3 điều ước tượng trưng cho 3 hành động thực tế trong một hệ thống:

Điều ước 1: Tạo ra một "Cơ hội việc làm" (POST /api/v1/genie/wish/job)

Lý do: Tạo mới một tài nguyên.

Điều ước 2: Thay đổi "Tâm trạng" (PATCH /api/v1/genie/wish/mood)

Lý do: Cập nhật một phần trạng thái hiện có.

Điều ước 3: Nhận một "Lời khuyên thông thái" (GET /api/v1/genie/wish/advice)

Lý do: Truy xuất dữ liệu ngẫu nhiên.

2. Lựa chọn mã trạng thái HTTP (Status Codes)
   Để giao tiếp tinh tế, Thần đèn cần trả về đúng mã lỗi:

201 Created / 200 OK: Khi điều ước được thực hiện thành công.

400 Bad Request: Khi người dùng ước một cách "mơ hồ" (thiếu dữ liệu, sai định dạng JSON).

403 Forbidden: Khi người dùng vi phạm quy tắc nghiệp vụ (Ước điều thứ 4, hoặc ước những điều bị cấm như "trở nên giàu có mà không làm việc").

429 Too Many Requests (Tùy chọn): Có thể dùng để báo hiệu việc hết lượt ước, nhưng trong bối cảnh này 403 là lựa chọn hợp lý nhất vì đây là một lệnh cấm mang tính logic.

3. Lưu trữ lịch sử
   Sử dụng một List<WishLog> lưu trong bộ nhớ (In-memory) để ghi lại: Nội dung điều ước, Thời gian, Trạng thái (Thành công/Bị từ chối) và Lý do.