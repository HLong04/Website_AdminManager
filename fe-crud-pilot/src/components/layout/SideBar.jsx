import { Link, NavLink, useNavigate } from 'react-router-dom'
import { logoutAuth } from '../service/AuthService'

const SideBar = ({ isOpen, onClose }) => {
  const token = localStorage.getItem('token')
  const navigator = useNavigate()

  const handleLogout = () => {
    logoutAuth(token)
      .then(() => {
        localStorage.clear()
        navigator('/')
      })
      .catch((error) => console.log(error))
  }

  return (
    <div
      id='sidebar'
      className={`text-white shadow-lg d-flex flex-column ${isOpen ? 'show-sidebar' : ''}`}
    >
      <button
        id='btn-off'
        type='button'
        className='btn btn-sm btn-outline-light d-md-none'
        onClick={onClose}
      >
        <i className='bi bi-x-lg'></i>
      </button>

      <Link
        to='/admin'
        className='sidebar-logo text-decoration-none d-flex align-items-center gap-2'
      >
        <i className='bi bi-shield-shaded text-primary fs-4'></i>
        <span className='fw-bold fs-5'>Admin Quản lý</span>
      </Link>

      <div className='nav flex-column flex-grow-1'>
        <NavLink to='/admin' end className='nav-link' data-target='Dashboard'>
          <i className='bi bi-speedometer2 me-2'></i>
          Tổng quan
        </NavLink>
        <NavLink to='/admin/brands' className='nav-link' data-target='Brands'>
          <i className='bi bi-tags me-2'></i>
          Thương hiệu
        </NavLink>
        <NavLink
          to='/admin/products'
          className='nav-link'
          data-target='Products'
        >
          <i className='bi bi-box-seam me-2'></i>
          Sản phẩm
        </NavLink>
      </div>

      <div className='nav flex-column mt-auto border-top border-secondary pt-3 pb-4'>
        <button
          onClick={handleLogout}
          className='nav-link text-start text-danger btn btn-link text-decoration-none w-100 fw-bold'
          style={{ boxShadow: 'none' }}
        >
          <i className='bi bi-box-arrow-left me-2'></i>
          Đăng xuất
        </button>
      </div>
    </div>
  )
}

export default SideBar
