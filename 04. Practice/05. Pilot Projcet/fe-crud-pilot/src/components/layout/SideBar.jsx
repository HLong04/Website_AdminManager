import { Link, NavLink } from 'react-router-dom'

const SideBar = ({ isOpen, onClose }) => {
  return (
    <div
      id='sidebar'
      className={`text-white shadow-lg ${isOpen ? 'show-sidebar' : ''}`}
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
        <span className='fw-bold fs-5'>Admin Manager</span>
      </Link>

      <div className='nav flex-column'>
        <NavLink to='/admin' end className='nav-link' data-target='Dashboard'>
          <i className='bi bi-speedometer2 me-2'></i>
          Dashboard
        </NavLink>
        <NavLink to='/admin/brands' className='nav-link' data-target='Brands'>
          <i className='bi bi-tags me-2'></i>
          Brands
        </NavLink>
        <NavLink
          to='/admin/products'
          className='nav-link'
          data-target='Products'
        >
          <i className='bi bi-box-seam me-2'></i>
          Products
        </NavLink>
        <NavLink
          to='/admin/customers'
          className='nav-link'
          data-target='Customers'
        >
          <i className='bi bi-people me-2'></i>
          Customers
        </NavLink>
      </div>
    </div>
  )
}

export default SideBar
