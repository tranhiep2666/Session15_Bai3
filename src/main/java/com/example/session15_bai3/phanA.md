Input (Query Parameters từ URL)
Controller nhận các tham số:
* page (int) → số trang (default = 0)
* size (int) → số bản ghi/trang (default = 10)
* status (String) → trạng thái đơn (VD: DELIVERING, CANCELLED, ALL)
* sortBy (String) → cột sắp xếp (createdAt, totalAmount)
* direction (String) → asc | desc

Output (Model trả về View)

* orders: danh sách đơn hàng (Page)
* currentPage
* totalPages
* selectedStatus
* sortBy
* direction


Giải pháp Spring Data JPA sẽ dùng:

* Page<T> → chứa dữ liệu + metadata phân trang
* Pageable → cấu hình page + size + sort
* Sort → sắp xếp


Browser (URL request)
↓
Controller
- Nhận param
- Validate sơ bộ
  ↓
  Service
- Xử lý bẫy dữ liệu
- Tạo Pageable
  ↓
  Repository (JPA)
- Query DB
  ↓
  Service
- Trả Page<Order>
  ↓
  Controller
- Đưa vào Model
  ↓
  View (Thymeleaf/JSP)