import { BrowserRouter, Navigate, Route, Routes } from 'react-router-dom'
import BrandSearch from './components/brand/BrandSearch'
import ProductSearch from './components/product/ProductSearch'
import ProductDelete from './components/product/ProductDelete'
import Dashboard from './components/layout/Dashboard'
import ProductForm from './components/product/ProductForm'
import BrandForm from './components/brand/BrandForm'
import BrandDelete from './components/brand/BrandDelete'
import Login from './components/auth/Login'
import AdminChangePassword from './components/profile/AdminChangPassword'
import AdminProfile from './components/profile/AdminProfile'
import ProtectedRoute from './components/router/ProtectedRoute'
import Unauthorized from './components/layout/Unauthorized'

function App() {
  return (
    <>
      <BrowserRouter>
        <Routes>
          <Route path='/login' element={<Login />} />
          <Route path='/' element={<Dashboard />} />
          <Route path='/unauthorized' element={<Unauthorized />} />

          <Route path='/admin' element={<Dashboard />} />
          <Route path='/admin/products' element={<ProductSearch />} />
          <Route path='/admin/brands' element={<BrandSearch />} />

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
          </Route>
          <Route path='*' element={<Navigate to={'/admin'} />} />
        </Routes>
      </BrowserRouter>
    </>
  )
}

export default App
