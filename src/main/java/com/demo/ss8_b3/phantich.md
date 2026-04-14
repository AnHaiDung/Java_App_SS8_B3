1. Input/Output:
   Input: Biến withdrawAmount.
   Output:  - Hợp lệ: Chấp nhận request và chuyển tiếp vào logic xử lý nghiệp vụ.
            - Không hợp lệ: Trả về mã lỗi 400 Bad Request kèm thông báo.
2. Custom Annotation:
   tạo một Annotation tên là @WithdrawVaild. Thay vì tạo nhiều annotation nhỏ, ta gộp logic vào một Validator để kiểm soát chặt chẽ luồng nghiệp vụ đặc thù này.
3. Các bước kiểm tra
   Bước 1 (Xử lý Null): Nếu giá trị là null, trả về true.
   Bước 2 (Kiểm tra giá trị tối thiểu): Kiểm tra nếu giá trị < 50.000 trả về false.
   Bước 3 (Kiểm tra bội số): Sử dụng toán tử chia lấy dư %. Nếu amount % 10000 != 0 trả về false.
   Bước 4: Nếu vượt qua tất cả trả về true.