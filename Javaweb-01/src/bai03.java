public class bai03 {
//    1. Phân tích bài toán
//
//    Trong bối cảnh hệ thống Cyber Center, cần xây dựng module gọi đồ ăn tại chỗ để:
//
//    Người chơi không cần rời máy
//    Hệ thống tự xử lý:
//    Kiểm tra kho
//    Trừ tiền tài khoản
//
//    Service chính:
//
//    OrderFoodService
//
//    Phụ thuộc:
//
//    InventoryRepository (kiểm tra số lượng món)
//    UserAccountRepository (kiểm tra & trừ tiền)
//
// Các dependency này phải được tiêm vào bằng Dependency Injection (DI) thông qua Spring ApplicationContext
//
// 2. Input / Output
// Input
//    username (String): tên tài khoản
//    foodName (String): tên món (ví dụ: "Mì xào bò")
//    quantity (int): số lượng
// Output
// Thành công:
//    Thông báo: "Đặt món thành công"
//    Trừ tiền tài khoản
//    Giảm số lượng trong kho
// Thất bại:
//            "Món ăn đã hết hàng" (kho = 0)
//            "Không đủ số dư" (tiền < giá món)
//            "Người dùng không tồn tại" (optional nâng cao)
//  3. Thiết kế kiến trúc (Loose Coupling + DI)
// Các thành phần
//1. Repository layer
//    InventoryRepository
//    getQuantity(foodName)
//    decrease(foodName, quantity)
//    UserAccountRepository
//    getBalance(username)
//    deduct(username, amount)
//2. Service layer
//    OrderFoodService
//    Không tự new
//    Nhận dependency qua DI
// Quan hệ (Dependency Injection)
//    OrderFoodService
//   ↓ (inject)
//    InventoryRepository
//   ↓
//   UserAccountRepository
//
//-> Không phụ thuộc trực tiếp implementation
//-> Đảm bảo loose coupling
// 4. Luồng xử lý (logic)
// Dạng gạch đầu dòng (chuẩn để nộp)
//    Nhận yêu cầu đặt món từ người dùng
//    Kiểm tra món ăn trong kho:
//    Nếu số lượng = 0 → trả về "Hết hàng"
//    Lấy giá món (có thể từ Inventory hoặc config)
//    Kiểm tra số dư tài khoản:
//    Nếu số dư < tổng tiền → trả về "Không đủ tiền"
//    Trừ tiền tài khoản
//    Giảm số lượng món trong kho
//    Trả về "Đặt món thành công"
//  5. Xử lý lỗi (Bẫy dữ liệu)
//Trường hợp 1: Hết hàng
//if (quantityInStock == 0)
//            → return "Món ăn đã hết hàng"
// Trường hợp 2: Không đủ tiền
//if (balance < totalPrice)
//            -> return "Không đủ số dư"
// Trường hợp 3: Dữ liệu không hợp lệ
//    username null
//    quantity ≤ 0
// -> return lỗi hợp lệ hóa dữ liệu
// 6. Áp dụng Dependency Injection
// Nguyên tắc
//    OrderFoodService:
// Không được new InventoryRepository
// Không được new UserAccountRepository
// Phải nhận từ:
//            -> Spring ApplicationContext
// Lợi ích
//    Dễ thay đổi database (MySQL → MongoDB)
//    Dễ test (mock repository)
//    Không phụ thuộc implementation cụ thể
}
