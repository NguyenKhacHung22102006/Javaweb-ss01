public class bai02 {
//     Nguyên nhân lỗi
//    @Component
//    public class PlaySession {
//        private double playTime = 0;
//    }
//
//️ Khi dùng @Component trong Spring Framework mà không chỉ định scope, mặc định Bean sẽ có scope:
//
//    Singleton
//
// Giải thích vì sao gây lỗi
//1. Singleton nghĩa là gì?
//
//    Trong Spring:
//
//    Chỉ có 1 instance duy nhất của Bean trong toàn bộ ứng dụng
//
// Tức là:
//
//    Tất cả máy trạm (client)
//    Tất cả user đăng nhập
//
//Đều dùng chung 1 object PlaySession
//
//2. Điều gì xảy ra trong hệ thống?
//
//    Giả sử:
//
//    Máy 01:
//    addTime(10);
//    Máy 02:
//    addTime(5);
//
// Thực tế biến playTime sẽ là:
//
//            15 (dùng chung)
//
//            Không phải mỗi máy 1 phiên riêng
// Tất cả bị dồn chung vào 1 bộ đếm
//
//3. Hậu quả
// Máy 01 chơi → Máy 02 cũng bị trừ tiền
// Dữ liệu bị ghi đè lẫn nhau
// Sai logic nghiệp vụ (mỗi user phải có session riêng)
//4. Gốc rễ vấn đề
//    Bean PlaySession:
//    Được quản lý bởi IoC Container
//    Nhưng lại có scope Singleton
//
//    Trong khi nghiệp vụ yêu cầu:
//
//    Mỗi lần login → phải tạo instance mới
//
// Kết luận
//
//    Bean PlaySession gây lỗi vì:
//
// Mặc định là Singleton
// Tất cả user dùng chung 1 instance
// Dẫn đến chia sẻ biến playTime
// Gây ra hiện tượng tính tiền sai giữa các máy
}
