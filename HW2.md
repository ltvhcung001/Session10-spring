1. Người dùng gửi yêu cầu đặt lịch khám nhưng bỏ trống tên bệnh nhân.
- Mã lỗi: 400 Bad Request
- Giải thích:
Yêu cầu (request) gửi lên không hợp lệ vì thiếu thông tin bắt buộc (tên bệnh nhân) mà hệ thống yêu cầu. Server không thể xử lý yêu cầu này do cú pháp hoặc dữ liệu đầu vào bị sai/thiếu.

2. Tìm kiếm hồ sơ bệnh án với ID là 999 nhưng trong Database không tồn tại.
- Mã lỗi: 404 Not Found
- Giải thích:
   Đây là lỗi thông báo rằng tài nguyên mà người dùng yêu cầu không tìm thấy trên máy chủ.
   Mặc dù kết nối đến server vẫn tốt, nhưng bản ghi cụ thể không có trong cơ sở dữ liệu, vì vậy server phải trả về 404 để báo cho client biết đối tượng này không tồn tại.

3. Hệ thống đang chạy thì Database MySQL bị sập, không thể truy vấn dữ liệu.
- Mã lỗi : 500 Internal Server Error
- Giải thích: 
Trong trường hợp này, người dùng có thể đã gửi yêu cầu đúng, nhưng phía server gặp sự cố kỹ thuật (Database bị sập) khiến nó không thể hoàn thành yêu cầu đó.

4. Người dùng nhập tuổi bệnh nhân là -5 (Dữ liệu không hợp lệ về mặt logic).
- Mã lỗi: 404
- Giải thích: xét mặt logic nghiệp vụ, tuổi không thể là số âm. Server từ chối xử lý vì dữ liệu đầu vào sai quy tắc logic đã định nghĩa.