public class bai01 {
//    Đoạn code sai
//    public RechargeService() {
//        // Lỗi: Tự khởi tạo thủ công (Hard-code dependency)
//        this.gateway = new InternalPaymentGateway();
//    }
//⚠ Giải thích
//1. Vi phạm nguyên lý IoC (Inversion of Control)
//    Theo nguyên lý IoC:
//    Đối tượng không nên tự tạo dependency, mà dependency phải được cung cấp từ bên ngoài.
//    Nhưng trong đoạn code:
// this.gateway = new InternalPaymentGateway();
//-> RechargeService tự khởi tạo PaymentGateway
//-> Không có sự "đảo ngược điều khiển"
//2. Làm mất tính linh hoạt (Loose Coupling)
//    RechargeService bị phụ thuộc chặt (tight coupling) vào InternalPaymentGateway
//    Nếu muốn thêm:
//    Momo
//    ZaloPay
// Bắt buộc phải sửa lại code trong class này
//-> Vi phạm nguyên lý:
// Open/Closed Principle (OCP) (không mở rộng được nếu không sửa code)
//3. Khó mở rộng và bảo trì
//    Khi hệ thống lớn:
//    Thêm cổng thanh toán mới -> sửa code cũ
//    Dễ gây lỗi dây chuyền
//    Không thể tái sử dụng linh hoạt
//4. Khó kiểm thử (Unit Test)
//    Không thể thay thế PaymentGateway bằng mock object
// Không test độc lập được RechargeService
// Kết luận
// Đoạn code sai vì:
// Hard-code dependency (new InternalPaymentGateway())
// Vi phạm IoC
// Làm mất tính loose coupling
// Khó mở rộng, bảo trì và kiểm thử
}
