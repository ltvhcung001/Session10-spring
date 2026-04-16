1.  Lấy danh sách toàn bộ bác sĩ

GET	/doctors

Trả về danh sách tất cả bác sĩ trong hệ thống.

2. Lấy thông tin chi tiết một bác sĩ

GET	/doctors/{id}

Trả về thông tin của một bác sĩ cụ thể dựa trên id.
3. Thêm mới một bác sĩ

POST /doctors
Tạo mới một bản ghi bác sĩ từ dữ liệu gửi lên.

4. Cập nhật thông tin bác sĩ

PUT	/doctors/{id}
Cập nhật toàn bộ thông tin của bác sĩ có id tương ứng.

5. Xóa bác sĩ khỏi hệ thống	

DELETE	/doctors/{id}

Xóa bỏ bản ghi bác sĩ có id tương ứng.