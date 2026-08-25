# Bài 2 — LLM cost

Chạy `mvn test`. Hai case có kết quả lần lượt `$0.00148500` và `$0.03225000` (định dạng audit scale 8).

`float`/`double` là IEEE-754 nhị phân: nhiều số thập phân, ví dụ `0.075`, không có biểu diễn nhị phân hữu hạn nên phép cộng/nhân tích lũy sai số. Số tiền cần xác định, tái lập và có quy tắc làm tròn rõ ràng; `BigDecimal` khởi tạo từ chuỗi cùng `HALF_UP` đáp ứng các yêu cầu này. Không dùng `new BigDecimal(double)` vì nó đem sai số nhị phân vào BigDecimal.
