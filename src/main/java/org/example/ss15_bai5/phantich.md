### 1. Thiết kế CSDL 

Hệ thống gồm 3 bảng chính:

- User
    - id
    - username

- Voucher
    - id
    - code
    - discountAmount
    - quantity (số lượt còn lại)
    - status (ACTIVE / INACTIVE)
    - expiryDate
    - version (dùng cho Optimistic Lock)

- UserVoucher (bảng trung gian)
    - id
    - userId
    - voucherId
    - usedAt

Quan hệ:
- User 1 - N UserVoucher
- Voucher 1 - N UserVoucher

---

### 2. Vì sao xảy ra lỗi "vượt quá số lượng"?

Khi nhiều user cùng lúc:

1. Cùng đọc quantity = 1
2. Cùng thấy còn voucher
3. Cùng trừ xuống 0

Không có kiểm soát đồng thời → xảy ra Race Condition  
Kết quả: nhiều người dùng vượt quá số lượng

---

### 3. Giải pháp xử lý Concurrency

Chọn: **Optimistic Locking (@Version)**

#### Cách hoạt động:
- Mỗi lần update sẽ kiểm tra version
- Nếu version thay đổi → throw OptimisticLockException

#### Lý do chọn:
- Hiệu năng cao (không khóa DB)
- Phù hợp hệ thống nhiều đọc - ít ghi
- Tránh deadlock

---

### 4. Luồng xử lý

1. User nhập mã voucher
2. Controller gọi Service
3. Service:
    - Kiểm tra:
        - voucher tồn tại
        - status ACTIVE
        - chưa hết hạn
        - còn quantity
        - user chưa dùng
    - Trừ quantity
    - Lưu UserVoucher
4. Nếu conflict → throw Exception
5. Controller catch → trả message thân thiện