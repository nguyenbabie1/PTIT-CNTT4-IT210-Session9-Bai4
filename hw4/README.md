Phần 1 – Giải pháp
Cách 1: Hidden Input
Dùng <input type="hidden"> để truyền dữ liệu giữa các bước
Data đi qua client ↔ server mỗi lần submit
Cách 2: @SessionAttributes
Lưu dữ liệu vào session trên server
Các bước dùng chung 1 object

 Phần 2 – So sánh & chọn
Hidden:
 Bảo mật kém (có thể sửa bằng F12)
Không tốn RAM server
Session:
 Bảo mật tốt
tốn RAM nếu không dọn
 Chọn: @SessionAttributes + phải gọi setComplete() để tránh tràn RAM