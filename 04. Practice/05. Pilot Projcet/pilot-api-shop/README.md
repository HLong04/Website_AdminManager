# PLAN PROJECT

## Day 1

### Lên plan api and db.

* Plan API:

## 1. Phân hệ PUBLIC & AUTH (Dùng chung, không cần đăng nhập)

        Phương thức,Endpoint,Chức năng (Mô tả)
        POST,/api/auth/login,Đăng nhập (Dành cho cả Customer và Employee). Trả về JWT Token.
        POST,/api/auth/register,Khách hàng đăng ký tài khoản mới.
        GET,/api/public/products,"Lấy danh sách sản phẩm (hỗ trợ phân trang, lọc theo Category/Branch)."
        GET,/api/public/products/{id},"Xem chi tiết 1 sản phẩm (bao gồm Photos, Attributes, Stocks)."
        GET,/api/public/categories,Lấy danh sách danh mục để hiển thị lên Menu.
        GET,/api/public/provinces,Lấy danh sách Tỉnh/Thành phố.

## 2. Phân hệ ADMIN (Yêu cầu JWT Token & Quyền Admin/Employee)

        Phương thức,Endpoint,Chức năng (Mô tả)
        GET,/api/admin/profile,Lấy thông tin cá nhân của Employee đang đăng nhập.
        PUT,/api/admin/profile,Cập nhật thông tin cá nhân/đổi mật khẩu của Employee.
        GET / POST,/api/admin/employees,Lấy danh sách / Thêm mới Nhân viên.
        PUT / DELETE,/api/admin/employees/{id},Cập nhật / Xóa (hoặc vô hiệu hóa) Nhân viên.
        GET / POST,/api/admin/customers,Lấy danh sách / Thêm mới Khách hàng.
        PUT,/api/admin/customers/{id}/lock,Khóa/Mở khóa tài khoản khách hàng (IsLocked).
        GET / POST,/api/admin/branches,Lấy danh sách / Thêm mới Chi nhánh.
        PUT / DELETE,/api/admin/branches/{id},Cập nhật / Xóa Chi nhánh.

## Nhóm Quản lý Kho & Sản phẩm

         Phương thức,Endpoint,Chức năng (Mô tả)
        GET / POST,/api/admin/categories,Quản lý Danh mục sản phẩm (CRUD).
        GET / POST,/api/admin/suppliers,Quản lý Nhà cung cấp (CRUD).
        GET / POST,/api/admin/products,Lấy danh sách / Thêm mới Sản phẩm gốc.
        PUT / DELETE,/api/admin/products/{id},Cập nhật / Xóa Sản phẩm gốc.
        GET / POST,/api/admin/products/{id}/photos,Xem / Thêm ảnh gallery cho 1 sản phẩm.
        DELETE,/api/admin/product-photos/{photoId},Xóa 1 bức ảnh cụ thể.
        GET / POST,/api/admin/products/{id}/attributes,"Xem / Thêm thuộc tính (Size, Màu...) cho sản phẩm."
        PUT / DELETE,/api/admin/product-attributes/{attrId},Sửa / Xóa 1 thuộc tính.
        GET / POST,/api/admin/products/{id}/stocks,Cập nhật số lượng tồn kho của 1 SP tại các chi nhánh (ProductStocks).

## Nhóm Quản lý Đơn hàng & Khuyến mãi

        Phương thức,Endpoint,Chức năng (Mô tả)
        GET,/api/admin/orders,Lấy danh sách toàn bộ đơn hàng.
        GET,/api/admin/orders/{id},Xem chi tiết 1 đơn hàng (kèm OrderDetails).
        PUT,/api/admin/orders/{id}/status,"Cập nhật trạng thái đơn (Duyệt đơn, Đang giao, Hoàn thành...)."
        GET / POST,/api/admin/vouchers,Quản lý Mã giảm giá (CRUD).
        GET / POST,/api/admin/shippers,Quản lý Đơn vị vận chuyển (CRUD).
        GET,/api/admin/payments,Xem lịch sử giao dịch thanh toán.

## 3. Phân hệ USER (Yêu cầu JWT Token của Customer)

        Phương thức,Endpoint,Chức năng (Mô tả)
        GET,/api/user/profile,Xem hồ sơ cá nhân.
        PUT,/api/user/profile,"Cập nhật thông tin (Địa chỉ, SDT) / Đổi mật khẩu."
        GET,/api/user/cart,Lấy toàn bộ thông tin Giỏ hàng hiện tại (kèm CartItems).
        POST,/api/user/cart/items,Thêm 1 sản phẩm vào giỏ hàng.
        PUT,/api/user/cart/items/{productId},Cập nhật số lượng (+ / -) của 1 sản phẩm trong giỏ.
        DELETE,/api/user/cart/items/{productId},Xóa 1 sản phẩm khỏi giỏ hàng.
        POST,/api/user/orders,Chốt đơn (Checkout) từ giỏ hàng sang Đơn hàng.
        GET,/api/user/orders,Xem lịch sử đơn hàng của bản thân.
        GET,/api/user/orders/{id},Xem chi tiết 1 đơn hàng đã đặt.
        POST,/api/user/payments/create-url,Tạo link thanh toán (Ví dụ VNPay/MoMo) cho đơn hàng.

* Database: DBShop...
    - Customer
    - Employee
    - Product
    - ProductPhoto
    - ProductAttribute
    - ProductStocks
    - Branch
    - Category
    - Order
    - OrderDetail
    - OrderStatus
    - Cart
    - CartItem
    - Voucher
    - Payment
    - Province
    - Shipper
    - Supplier

## Day 2: Hoàn thành CRUD Category, Customer, Supplier, Shipper, VouCher
- Tích hợp MapStruct để tự động ánh xạ dữ liệu (Mapping) giữa Entity và DTO.
- Xây dựng BaseMapper dùng chung để tối ưu code tái sử dụng.
- Áp dụng Java Record để thiết kế DTO siêu gọn, kết hợp Validation (@NotBlank, @Email, @Min,...).
- Tạo file AppConstants quản lý hằng số (phân trang, sắp xếp) tránh lỗi Magic Strings.
- Fix triệt để lỗi Hibernate tự động đẻ thêm cột (Cấu hình ddl-auto=none và PhysicalNamingStrategyStandardImpl).
- Cấu hình SecurityConfigmcơ bản (Tích hợp BCrypt & Tắt chặn CSRF).

## Days 3

## Days 4