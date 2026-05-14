import { useEffect, useState } from 'react'
import AdminLayout from '../layout/AdminLayout'
import { deleteCustomer, getCustomerId } from '../service/CustomerService'
import { useNavigate, useParams } from 'react-router-dom'

const CustomerDelete = () => {
  const { id } = useParams()
  const [customer, setCustomer] = useState(null)
  const navigator = useNavigate()

  useEffect(() => {
    getCustomerId(id)
      .then((response) => setCustomer(response.data))
      .catch((error) => console.log(error))
  }, [id])

  const removeCustomer = () => {
    deleteCustomer(id)
      .then(() => {
        navigator('/admin/customers', {
          state: { message: 'Xoá thành công!', type: 'success' },
        })
      })
      .catch((error) => {
        console.log(error)
      })
  }

  if (!customer) return <AdminLayout>Đang tải...</AdminLayout>

  return (
    <AdminLayout>
      <div className='row justify-content-center'>
        <div className='col-lg-9'>
          <div
            className='alert alert-danger border-0 shadow-sm mb-4 d-flex align-items-center'
            role='alert'
          >
            <i className='bi bi-exclamation-triangle-fill fs-3 me-3'></i>
            <div>
              <h5 className='alert-heading fw-bold mb-1'>
                Thao tác nguy hiểm!
              </h5>
              <p className='mb-0'>
                Xóa khách hàng này có thể làm{' '}
                <strong>
                  mất toàn bộ lịch sử mua hàng, điểm tích lũy và giỏ hàng
                </strong>{' '}
                của họ. Bạn có chắc chắn muốn tiếp tục?
              </p>
            </div>
          </div>

          <div className='card shadow-sm border-0 overflow-hidden'>
            <div className='row g-0'>
              {/* AVATAR KHÁCH HÀNG */}
              <div className='bg-light d-flex align-items-center justify-content-center p-4'></div>

              <div className='col-md-8'>
                <div className='card-body p-4 h-100 d-flex flex-column'>
                  <div className='d-flex justify-content-between align-items-start mb-2'>
                    <span className='text-muted small uppercase fw-semibold'>
                      ID Khách hàng: #{id}
                    </span>
                    <span
                      className={`badge ${
                        customer.isActive
                          ? 'bg-success-subtle text-success'
                          : 'bg-danger-subtle text-danger'
                      }`}
                    >
                      {customer.isActive ? 'Đang hoạt động' : 'Đã khóa'}
                    </span>
                  </div>

                  <h2 className='fw-bold text-dark mb-4'>
                    {customer.accountName}
                  </h2>

                  <div className='row g-3 mb-4 flex-grow-1'>
                    <div className='col-12'>
                      <p className='text-muted mb-1 small uppercase fw-semibold'>
                        <i className='bi bi-envelope me-1'></i> Email
                      </p>
                      <p className='fw-medium text-dark'>{customer.email}</p>
                    </div>
                    <div className='col-12'>
                      <p className='text-muted mb-1 small uppercase fw-semibold'>
                        <i className='bi bi-telephone me-1'></i> Số điện thoại
                      </p>
                      <p className='fw-medium text-dark'>{customer.phone}</p>
                    </div>
                    <div className='col-12'>
                      <p className='text-muted mb-1 small uppercase fw-semibold'>
                        <i className='bi bi-geo-alt me-1'></i> Địa chỉ mặc định
                      </p>
                      <p className='text-dark small'>{customer.address}</p>
                    </div>
                  </div>

                  <div className='d-flex gap-3 pt-3 border-top'>
                    <button
                      type='button'
                      className='btn btn-light border px-4 flex-grow-1 py-2 fw-semibold'
                      onClick={() => navigator('/admin/customers')}
                    >
                      Hủy bỏ
                    </button>
                    <button
                      type='button'
                      className='btn btn-danger px-4 flex-grow-1 py-2 fw-bold shadow-sm'
                      onClick={removeCustomer}
                    >
                      <i className='bi bi-trash3-fill me-2'></i>
                      Xóa khách hàng
                    </button>
                  </div>
                </div>
              </div>
            </div>
          </div>
        </div>
      </div>
    </AdminLayout>
  )
}

export default CustomerDelete
