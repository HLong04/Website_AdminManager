import { useEffect, useState } from 'react'
import AdminLayout from '../layout/AdminLayout'
import './DashboardUI.css'
import {
  totalDashboard,
  totalDashboardAdmin,
} from '../service/DashboardService'

const DashboardUI = () => {
  const role = localStorage.getItem('role')
  const token = localStorage.getItem('token')
  const [totalProducts, setTotalProducts] = useState(0)
  const [totalBrands, setTotalBrands] = useState(0)

  useEffect(() => {
    let fetchApi
    if (role === 'ADMIN' && token) {
      fetchApi = totalDashboard()
    } else {
      fetchApi = totalDashboardAdmin()
    }
    fetchApi
      .then((response) => {
        setTotalBrands(response.data.totalBrands)
        setTotalProducts(response.data.totalProducts)
      })
      .catch((error) => console.error(error))
  }, [role, token])

  return (
    <AdminLayout>
      <div className='row g-3 mb-4'>
        <div className='col-12 col-md-4'>
          <div className='stat-card'>
            <div className='stat-card-header'>
              <span className='stat-card-label'>Sản phẩm</span>
              <div className='stat-card-icon blue'>
                <i className='bi bi-box-seam'></i>
              </div>
            </div>
            <div className='stat-card-value'>{totalProducts}</div>
            <div className='stat-card-desc'>Tổng sản phẩm</div>
          </div>
        </div>

        <div className='col-12 col-md-4'>
          <div className='stat-card'>
            <div className='stat-card-header'>
              <span className='stat-card-label'>Thương hiệu</span>
              <div className='stat-card-icon green'>
                <i className='bi bi-tag'></i>
              </div>
            </div>
            <div className='stat-card-value'>{totalBrands}</div>
            <div className='stat-card-desc'>Tổng thương hiệu</div>
          </div>
        </div>
      </div>
    </AdminLayout>
  )
}

export default DashboardUI
