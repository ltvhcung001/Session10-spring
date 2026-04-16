1. Lấy tất cả lịch hẹn của một bác sĩ cụ thể
- endpoint: GET /doctors/{doctorId}/appointments
- Giải thích:
  - doctors: Tài nguyên cha.
  - {doctorId}: Định danh cụ thể của bác sĩ.
  - appointments: Tài nguyên con thuộc về bác sĩ đó.
  - Ý nghĩa: Truy xuất danh sách các lịch hẹn nằm trong phạm vi quản lý của bác sĩ có ID tương ứng.
2. Lấy một đơn thuốc cụ thể của một bệnh nhân cụ thể
- endpoint: GET /patients/{patientId}/prescriptions/{prescriptionId}
-  Giải thích:
    - patients/{patientId}: Xác định bệnh nhân sở hữu đơn thuốc.
    - prescriptions/{prescriptionId}: Xác định chính xác đơn thuốc cần tìm trong danh sách đơn thuốc của bệnh nhân đó.
    - Ý nghĩa: Đảm bảo tính bảo mật và logic, giúp hệ thống hiểu rằng đơn thuốc này phải thuộc về bệnh nhân được chỉ định.

4. Thêm một đơn thuốc mới cho bệnh nhân
- endpoint: POST /patients/{patientId}/prescriptions
- Giải thích:
  - patients/{patientId}: Xác định đối tượng cha sẽ tiếp nhận tài nguyên con mới.
  - prescriptions: Tập hợp các đơn thuốc của bệnh nhân đó.
  - Ý nghĩa: Hành động này có nghĩa là "Tạo một đơn thuốc mới và gán nó vào hồ sơ của bệnh nhân có ID là {patientId}".