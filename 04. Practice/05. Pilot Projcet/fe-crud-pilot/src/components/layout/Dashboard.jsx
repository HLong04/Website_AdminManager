import { useEffect, useState } from 'react'
import AdminLayout from '../layout/AdminLayout'
import './DashboardUI.css'
import { totalDashboard } from '../service/DashboardService'

const DashboardUI = () => {
  const [totalProducts, setTotalProducts] = useState(0)
  const [totalBrands, setTotalBrands] = useState(0)
  const [totalCustomers, setTotalCustomers] = useState(0)

  useEffect(() => {
    totalDashboard()
      .then((response) => {
        setTotalBrands(response.data.totalBrands)
        setTotalProducts(response.data.totalProducts)
        setTotalCustomers(response.data.totalCustomers)
      })
      .catch((error) => console.log(error))
  }, [])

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
            <div className='stat-card-desc'>Tổng brands</div>
          </div>
        </div>

        <div className='col-12 col-md-4'>
          <div className='stat-card'>
            <div className='stat-card-header'>
              <span className='stat-card-label'>Khách hàng</span>
              <div className='stat-card-icon amber'>
                <i className='bi bi-people'></i>
              </div>
            </div>
            <div className='stat-card-value'>{totalCustomers}</div>
            <div className='stat-card-desc'>Tổng khách hàng</div>
          </div>
        </div>
      </div>
    </AdminLayout>
  )
}

export default DashboardUI
