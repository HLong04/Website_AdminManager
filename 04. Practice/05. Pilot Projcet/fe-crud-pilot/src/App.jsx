import { BrowserRouter, Navigate, Route, Routes } from 'react-router-dom'
import BrandSearch from './components/brand/BrandSearch'
import ProductSearch from './components/product/ProductSearch'
import ProductDelete from './components/product/ProductDelete'
import CustomerSearch from './components/customer/CustomerSearch'
import CustomerForm from './components/customer/CustomerForm'
import Dashboard from './components/layout/Dashboard'
import ProductForm from './components/product/ProductForm'
import BrandForm from './components/brand/BrandForm'
import BrandDelete from './components/brand/BrandDelete'
import CustomerDelete from './components/customer/CustomerDelete'
import Login from './components/auth/Login'
import AdminChangePassword from './components/profile/AdminChangPassword'
import ChangePassword from './components/customer/ChangPassWord'
import AdminProfile from './components/profile/AdminProfile'
import Register from './components/auth/Register'
import ProtectedRoute from './components/router/ProtectedRoute'
import Unauthorized from './components/layout/Unauthorized'

function App() {
  return (
    <>
      <BrowserRouter>
        <Routes>
          <Route path='/login' element={<Login />} />
          <Route path='/register' element={<Register />} />
          <Route path='/' element={<Dashboard />} />
          <Route path='/unauthorized' element={<Unauthorized />} />

          <Route path='/admin' element={<Dashboard />} />
          <Route path='/admin/products' element={<ProductSearch />} />
          <Route path='/admin/brands' element={<BrandSearch />} />
          <Route path='/admin/customers' element={<CustomerSearch />} />

          <Route element={<ProtectedRoute />}>
            <Route
              path='/admin/change-password'
              element={<AdminChangePassword />}
            />
            <Route path='/admin/profile' element={<AdminProfile />} />

            {/* Product */}
            <Route path='/admin/products/create' element={<ProductForm />} />
            <Route path='/admin/products/edit/:id' element={<ProductForm />} />
            <Route
              path='/admin/products/delete/:id'
              element={<ProductDelete />}
            />

            {/* Brand */}
            <Route path='/admin/brands/create' element={<BrandForm />} />
            <Route path='/admin/brands/edit/:id' element={<BrandForm />} />
            <Route path='/admin/brands/delete/:id' element={<BrandDelete />} />

            {/* Customer */}
            <Route path='/admin/customers/create' element={<CustomerForm />} />
            <Route
              path='/admin/customers/edit/:id'
              element={<CustomerForm />}
            />
            <Route
              path='/admin/customers/delete/:id'
              element={<CustomerDelete />}
            />
            <Route
              path='/admin/customers/change-password/:id'
              element={<ChangePassword />}
            />
          </Route>
          <Route path='*' element={<Navigate to={'/admin'} />} />
        </Routes>
      </BrowserRouter>
    </>
  )
}

export default App
