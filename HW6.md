1. Ba điểm sai RESTful trong API POST /api/doctor/update-info?id=10

- Dùng POST cho cập nhật: cập nhật tài nguyên nên dùng PUT hoặc PATCH, không dùng POST nếu không phải tạo mới.
- Path chứa động từ update-info: REST ưu tiên danh từ đại diện cho resource, không đặt theo hành động.
- Truyền id bằng query param: với một resource cụ thể, id nên nằm trong path để URL rõ nghĩa và nhất quán.
Ngoài ra, tên resource nên nhất quán ở dạng số nhiều, ví dụ doctors thay vì doctor.

2. URL đúng chuẩn
- Nếu cập nhật toàn bộ bác sĩ: PUT /api/v1/doctors/10
- Nếu chỉ cập nhật một phần thông tin: PATCH /api/v1/doctors/10
Với project hiện tại, do đã cấu hình context path là /api/v1, URL đầy đủ nên là /api/v1/doctors/10.

3. Body JSON theo camelCase
```json
{
"firstName": "Nguyen",
"lastName": "Van A",
"specializationName": "Cardiology",
"phoneNumber": "0901234567",
"email": "nguyenvana@example.com"
}
```

Response mẫu
Khi cập nhật thành công, status 200:

```json
{
"timestamp": "2026-04-20T10:15:30",
"status": 200,
"error": "OK",
"message": "Cập nhật thông tin bác sĩ thành công",
"path": "/api/v1/doctors/10",
"data": {
"id": 10,
"firstName": "Nguyen",
"lastName": "Van A",
"specializationName": "Cardiology"
}
}
```
Khi ID không tồn tại, status 404:

```json
{
"timestamp": "2026-04-20T10:15:30",
"status": 404,
"error": "Not Found",
"message": "Không tìm thấy bác sĩ với ID: 10",
"path": "/api/v1/doctors/10"
}
```