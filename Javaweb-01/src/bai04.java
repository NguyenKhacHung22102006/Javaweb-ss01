public class bai04 {
//    1. Phân tích bài toán
//
//    Hệ thống cần gửi thông báo khi trừ tiền thành công:
//
//    Qua EmailSender
//    Qua SmsSender
//
//    Service chính:
//
//    NotificationService
//
// Cần tiêm dependency bằng DI trong Spring Framework
//
// 2. Yêu cầu đặc biệt (bẫy dữ liệu)
//    Dịch vụ SMS có thể bị gián đoạn mạng
//-> Hệ thống phải:
//    Không crash
//    Có thể fallback (chỉ gửi email)
//️ 3. Hai giải pháp DI
// Giải pháp 1: Constructor Injection
//    Dependency được truyền qua constructor khi khởi tạo object
// Giải pháp 2: Field Injection
//    Dùng @Autowired trực tiếp vào biến
// 4. Bảng so sánh
//    Tiêu chí	Constructor Injection	Field Injection
//    Cách hoạt động	Inject qua constructor	Inject trực tiếp vào field
//    Tính rõ ràng	 Rõ dependency ngay khi tạo object	 Bị ẩn, khó nhìn
//    Tính bất biến (immutability)	 Có thể dùng final	 Không dùng được final
//    Test (Unit Test)	 Dễ mock, dễ test	 Khó test, phải dùng Spring context
//    Loose Coupling	 Cao	 Thấp hơn
//    Phát hiện lỗi sớm	 Lỗi ngay khi thiếu dependency	 Lỗi runtime
//    Xử lý lỗi SMS (bẫy)	 Dễ kiểm soát logic fallback	 Khó kiểm soát
//    Khuyến nghị Spring	 Best Practice	 Không khuyến khích
// 5. Phân tích theo bẫy dữ liệu
// Với Field Injection
//    Không kiểm soát được dependency khi khởi tạo
//    Nếu SmsSender lỗi:
//    Khó mock để test fallback
//    Dễ gây lỗi runtime
// Với Constructor Injection
//    Có thể:
//    Inject mock SmsSender (giả lập lỗi mạng)
//
//    Test logic:
//
//    SMS lỗi -> fallback Email
//    Đảm bảo hệ thống vẫn hoạt động ổn định
}
