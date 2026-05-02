# PLAN PROJECT

## Day 1

### Các công cụ hỗ trợ:

#### BE

- Java version 21
- framework:
    - Lombok
- RESTful API

#### FE

- ReactJS
- framework:
    - Boostrap 5

### Lên plan api and db.

* Plan API:

## 1. Phân hệ PUBLIC & AUTH (Dùng chung, không cần đăng nhập)

    Phương thức,Endpoint,Chức năng (Mô tả)
    POST,/api/auth/login,Đăng nhập (Customer/Employee). Trả về JWT Token.
    POST,/api/auth/register,Khách hàng đăng ký tài khoản mới.
    POST,/api/auth/refresh,(Mới) Xin cấp lại JWT Token mới khi token cũ hết hạn.
    GET,/api/products,"Lấy danh sách sản phẩm."
    GET,/api/products/{id},Xem chi tiết 1 sản phẩm.
    GET,/api/categories,Lấy danh sách danh mục.
    GET,/api/provinces,Lấy danh sách Tỉnh/Thành phố.

## 2. Phân hệ ADMIN (Yêu cầu JWT Token & Quyền Admin/Employee)

    Phương thức,Endpoint,Chức năng (Mô tả)
    GET,/api/admin/profile,Lấy thông tin cá nhân của Employee.
    PUT,/api/admin/profile,Cập nhật thông tin cá nhân.
    PATCH,/api/admin/profile/password,(Tối ưu) Đổi mật khẩu.
    GET / POST,/api/admin/employees,Lấy danh sách / Thêm mới Nhân viên.
    PUT / DELETE,/api/admin/employees/{id},Cập nhật / Xóa Nhân viên.
    GET / POST,/api/admin/customers,Lấy danh sách / Thêm mới Khách hàng.
    PATCH,/api/admin/customers/{id}/lock,(Sửa PUT thành PATCH) Khóa tài khoản khách hàng.
    PATCH,/api/admin/customers/{id}/unlock,(Mới) Mở khóa tài khoản khách hàng.
    GET / POST,/api/admin/brands,Lấy danh sách / Thêm mới Thương hiệu.
    PUT / DELETE,/api/admin/brands/{id},Cập nhật / Xóa Thương hiệu.

## Nhóm Quản lý Kho & Sản phẩm

    Phương thức,Endpoint,Chức năng (Mô tả)
    GET / POST,/api/admin/categories,Quản lý Danh mục (CRUD).
    GET / POST,/api/admin/suppliers,Quản lý Nhà cung cấp (CRUD).
    GET / POST,/api/admin/products,Lấy danh sách / Thêm mới Sản phẩm.
    PUT / DELETE,/api/admin/products/{id},Cập nhật / Xóa Sản phẩm.
    GET / POST,/api/admin/products/{id}/photos,Xem / Thêm ảnh gallery cho 1 sản phẩm.
    DELETE,/api/admin/product-photos/{photoId},Xóa 1 bức ảnh cụ thể.
    GET / POST,/api/admin/products/{id}/attributes,Xem / Thêm thuộc tính cho sản phẩm.
    PUT / DELETE,/api/admin/product-attributes/{attrId},Sửa / Xóa 1 thuộc tính.

## Nhóm Quản lý Đơn hàng & Khuyến mãi

    Phương thức,Endpoint,Chức năng (Mô tả)
    GET,/api/admin/orders,Lấy danh sách đơn hàng.
    GET,/api/admin/orders/{id},Xem chi tiết 1 đơn hàng.
    PATCH,/api/admin/orders/{id}/status,Cập nhật trạng thái đơn hàng.
    GET / POST,/api/admin/vouchers,Quản lý Mã giảm giá (CRUD).
    GET / POST,/api/admin/shippers,Quản lý Đơn vị vận chuyển (CRUD).

## 3. Phân hệ USER (Yêu cầu JWT Token của Customer)

    Phương thức,Endpoint,Chức năng (Mô tả)
    GET,/api/user/profile,Xem hồ sơ cá nhân.
    PUT,/api/user/profile,"Cập nhật thông tin (Địa chỉ, SDT)."
    PATCH,/api/user/profile/password,(Tối ưu) Đổi mật khẩu.
    GET,/api/user/cart,Lấy giỏ hàng của user hiện tại.
    POST,/api/user/cart/items,Thêm 1 sản phẩm vào giỏ hàng.
    PUT,/api/user/cart/items/{productId},Cập nhật số lượng của 1 sản phẩm trong giỏ.
    DELETE,/api/user/cart/items/{productId},Xóa 1 sản phẩm khỏi giỏ hàng.
    DELETE,/api/user/cart,(Mới) Xóa sạch giỏ hàng.
    POST,/api/user/orders,Chốt đơn (Checkout).
    GET,/api/user/orders,Xem lịch sử đơn hàng của bản thân.
    GET,/api/user/orders/{id},Xem chi tiết 1 đơn hàng đã đặt.

* Database: DBShop...
    - Customer
    - Employee
    - Product
    - ProductPhoto
    - ProductAttribute
    - Brand
    - Category
    - Order
    - OrderDetail
    - OrderStatus
    - Cart
    - CartItem
    - Voucher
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

## Day 3: Cấu trúc Database & Hoàn thiện các Controller Vệ tinh (Customer, Employee, Product...)

- Chuẩn hóa RESTful API: Xây dựng thành công bộ Form chuẩn cho các Controller (SupplierController, CategoryController,
  VoucherController, CartController) với đầy đủ các tiêu chuẩn:
- Phân trang chuẩn (Pageable, PageRequest).
- Trả về đúng HTTP Status Code (201 CREATED, 204 NO CONTENT, 200 OK).
- Bảo mật & Phân quyền (Security): Tích hợp cứng cáp @PreAuthorize để phân tách quyền hạn rõ ràng (ADMIN được
  Thêm/Sửa/Xóa, EMPLOYEE chỉ được Xem/Tìm kiếm). Tách biệt rõ ràng API của Admin và User (đặc biệt ở module Voucher và
  Cart) để phục vụ UI Frontend.
- Tái cấu trúc Database (Refactoring):
    + Xử lý thành công pha nhầm lẫn nghiệp vụ: Refactor toàn diện từ Branch (Chi nhánh) sang Brand (Thương hiệu) xuyên
      suốt từ Entity, DTO, Mapper, Service đến Controller.
    + Chốt phương án thiết kế kho: Lựa chọn mô hình Shop 1 kho tập trung, loại bỏ bảng ProductStock dư thừa và tích hợp
      trực tiếp cột stockQuantity vào bảng Product.

## Day 4: Clean Code, Fix Configuration, Tối ưu hóa hệ thống & Update API

## Days 5: Security and jwt (Jave web token)