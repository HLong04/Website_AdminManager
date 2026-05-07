# 🚀 PROJECT PLAN

---

## 📅 Day 1 — Setup & Planning

### 🔧 Tech Stack

#### Backend (BE)

* Java 21
* Spring Boot
* Lombok
* RESTful API

#### Frontend (FE)

* React
* Bootstrap 5

---

### 📌 API Design

#### 1. Public & Auth (Không cần đăng nhập)

| Method | Endpoint             | Description            |
| ------ | -------------------- | ---------------------- |
| POST   | `/api/auth/login`    | Đăng nhập → trả về JWT |
| POST   | `/api/auth/register` | Đăng ký user           |
| POST   | `/api/auth/refresh`  | Refresh token          |
| GET    | `/api/products`      | Danh sách sản phẩm     |
| GET    | `/api/products/{id}` | Chi tiết sản phẩm      |
| GET    | `/api/categories`    | Danh mục               |
| GET    | `/api/provinces`     | Tỉnh/Thành             |

---

#### 2. Admin (Yêu cầu JWT + Role)

##### 👤 Profile

| Method | Endpoint                      | Description  |
| ------ | ----------------------------- | ------------ |
| GET    | `/api/admin/profile`          | Xem info     |
| PUT    | `/api/admin/profile`          | Update info  |
| PATCH  | `/api/admin/profile/password` | Đổi password |

##### 👥 Employee & Customer

| Method       | Endpoint                           | Description     |
| ------------ | ---------------------------------- | --------------- |
| GET / POST   | `/api/admin/employees`             | List / Create   |
| PUT / DELETE | `/api/admin/employees/{id}`        | Update / Delete |
| GET / POST   | `/api/admin/customers`             | List / Create   |
| PATCH        | `/api/admin/customers/{id}/lock`   | Lock            |
| PATCH        | `/api/admin/customers/{id}/unlock` | Unlock          |

##### 🏷️ Brand

| Method       | Endpoint                 | Description     |
| ------------ | ------------------------ | --------------- |
| GET / POST   | `/api/admin/brands`      | List / Create   |
| PUT / DELETE | `/api/admin/brands/{id}` | Update / Delete |

---

### 📦 Product & Inventory

| Method       | Endpoint                   | Description     |
| ------------ | -------------------------- | --------------- |
| GET / POST   | `/api/admin/categories`    | CRUD Category   |
| GET / POST   | `/api/admin/suppliers`     | CRUD Supplier   |
| GET / POST   | `/api/admin/products`      | List / Create   |
| PUT / DELETE | `/api/admin/products/{id}` | Update / Delete |

##### 📷 Product Media

| Method     | Endpoint                              | Description  |
| ---------- | ------------------------------------- | ------------ |
| GET / POST | `/api/admin/products/{id}/photos`     | Gallery      |
| DELETE     | `/api/admin/product-photos/{photoId}` | Delete photo |

##### ⚙️ Product Attributes

| Method       | Endpoint                                 | Description     |
| ------------ | ---------------------------------------- | --------------- |
| GET / POST   | `/api/admin/products/{id}/attributes`    | Attributes      |
| PUT / DELETE | `/api/admin/product-attributes/{attrId}` | Update / Delete |

---

### 🧾 Order & Promotion

| Method     | Endpoint                        | Description   |
| ---------- | ------------------------------- | ------------- |
| GET        | `/api/admin/orders`             | List orders   |
| GET        | `/api/admin/orders/{id}`        | Order detail  |
| PATCH      | `/api/admin/orders/{id}/status` | Update status |
| GET / POST | `/api/admin/vouchers`           | CRUD Voucher  |
| GET / POST | `/api/admin/shippers`           | CRUD Shipper  |

---

#### 3. User (Customer)

| Method | Endpoint                     | Description     |
| ------ | ---------------------------- | --------------- |
| GET    | `/api/user/profile`          | Profile         |
| PUT    | `/api/user/profile`          | Update          |
| PATCH  | `/api/user/profile/password` | Change password |

##### 🛒 Cart

| Method | Endpoint                           | Description     |
| ------ | ---------------------------------- | --------------- |
| GET    | `/api/user/cart`                   | Get cart        |
| POST   | `/api/user/cart/items`             | Add item        |
| PUT    | `/api/user/cart/items/{productId}` | Update quantity |
| DELETE | `/api/user/cart/items/{productId}` | Remove item     |
| DELETE | `/api/user/cart`                   | Clear cart      |

##### 📦 Orders

| Method | Endpoint                | Description   |
| ------ | ----------------------- | ------------- |
| POST   | `/api/user/orders`      | Checkout      |
| GET    | `/api/user/orders`      | Order history |
| GET    | `/api/user/orders/{id}` | Order detail  |

---

### 🗄️ Database

* Customer
* Employee
* Product
* ProductPhoto
* ProductAttribute
* Brand
* Category
* Order
* OrderDetail
* OrderStatus
* Cart
* CartItem
* Voucher
* Province
* Shipper
* Supplier

---

## 📅 Day 2 — Core CRUD + Optimization

* CRUD:

  * Category, Customer, Supplier, Shipper, Voucher
* Mapping:

  * MapStruct + BaseMapper
* DTO:

  * Java Record + Validation
* Constants:

  * AppConstants (pagination, sorting)
* Fix Hibernate config:

  * `ddl-auto=none`
  * Naming strategy chuẩn
* Security:

  * Basic config + BCrypt + disable CSRF

---

## 📅 Day 3 — Controller & Database Refactor

### 🔹 RESTful chuẩn

* Pagination (`Pageable`)
* HTTP Status chuẩn:

  * 200, 201, 204

### 🔐 Security

* `@PreAuthorize`:

  * ADMIN: full quyền
  * EMPLOYEE: read-only

### 🔄 Refactor DB

* Branch → Brand (fix toàn hệ thống)
* Bỏ `ProductStock` → dùng `stockQuantity`

---

## 📅 Day 4 — Clean Code & Optimization

* Refactor code
* Fix config
* Optimize system

---

## 📅 Day 5 — Security & JWT

* Login + JWT
* Logout + revoke token
* Role-based authorization

---

## 📅 Day 6 — UI Design

* Thiết kế giao diện
* Kết nối API

