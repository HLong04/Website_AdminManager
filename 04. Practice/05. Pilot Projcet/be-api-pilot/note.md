Nhiệm vụ hôm nay:
tích hợp cho search cho UI.
muốn vào trang login thì bắt buộc phải đăng nhập có role admin.

hiển thị list customer bên UI test chưa có thật. 


            <Route path='/admin' element={<Dashboard />} />
            <Route path='/admin/products' element={<ProductSearch />} />
            <Route path='/admin/brands' element={<BrandSearch />} />
            <Route path='/admin/customers' element={<CustomerSearch />} />
