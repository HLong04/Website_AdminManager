import { useNavigate, useParams } from 'react-router-dom'
import AdminLayout from '../layout/AdminLayout'
import { deleteBrand, getBrandId } from '../service/BrandService'
import { useEffect, useState } from 'react'

const BrandDelete = () => {
  const { id } = useParams()
  const navigator = useNavigate()
  const [brand, setBrand] = useState(null)
  const [error, setError] = useState('')

  useEffect(() => {
    getBrandId(id)
      .then((response) => setBrand(response.data))
      .catch((error) => console.log(error))
  }, [id])

  const removeBrand = () => {
    deleteBrand(id)
      .then(
        () =>
          window.confirm(
            'Bạn có chắc chắn muốn xoá thương hiệu này không? Khi bạn xoá thì sẽ mất hoàn toàn dữ liệu của sản phẩm liên quan.',
          ) &&
          navigator('/admin/brands', {
            state: { message: 'Xóa thành công!', type: 'success' },
          }),
      )
      .catch((error) => {
        setError(error)
      })
  }

  if (!brand) return <AdminLayout>Đang tải...</AdminLayout>

  return (
    <AdminLayout>
      <div className='row justify-content-center'>
        <div className='col-lg-9'>
          {/* ✅ Hiện lỗi từ BE nếu có */}
          {error ? (
            <div className='alert alert-warning border-0 shadow-sm mb-4 d-flex align-items-center'>
              <i className='bi bi-exclamation-triangle-fill fs-3 me-3'></i>
              <div>
                <h5 className='alert-heading fw-bold mb-1'>Không thể xóa!</h5>
                <p className='mb-0'>{error}</p>
              </div>
            </div>
          ) : (
            <div className='alert alert-danger border-0 shadow-sm mb-4 d-flex align-items-center'>
              <i className='bi bi-exclamation-triangle-fill fs-3 me-3'></i>
              <div>
                <h5 className='alert-heading fw-bold mb-1'>Cảnh báo!</h5>
                <p className='mb-0'>Hành động này không thể hoàn tác!</p>
              </div>
            </div>
          )}

          <div className='card shadow-sm border-0 overflow-hidden'>
            <div className='row g-0'>
              <div
                className='col-md-4 bg-light d-flex align-items-center justify-content-center p-4'
                style={{ minHeight: '250px' }}
              >
                <img
                  src={`http://localhost:8080/uploads/brands/${brand.logo}`}
                  className='img-fluid rounded-circle shadow-sm bg-white p-2'
                  alt={brand.brandName}
                  style={{
                    width: '180px',
                    height: '180px',
                    objectFit: 'contain',
                  }}
                />
              </div>

              <div className='col-md-8'>
                <div className='card-body p-4 h-100 d-flex flex-column'>
                  <div className='d-flex justify-content-between align-items-start mb-2'>
                    <span className='text-muted small fw-semibold'>
                      Mã thương hiệu: {id}
                    </span>
                    <span
                      className={`badge ${brand.status ? 'bg-success-subtle text-success' : 'bg-danger-subtle text-danger'}`}
                    >
                      {brand.status ? 'Đang hoạt động' : 'Tạm khóa'}
                    </span>
                  </div>

                  <h2 className='fw-bold text-dark mb-4'>{brand.brandName}</h2>

                  <div className='mb-4 flex-grow-1'>
                    <p className='text-muted mb-2 small fw-semibold'>
                      Mô tả chi tiết
                    </p>
                    <p className='text-dark small bg-light p-3 rounded border border-light'>
                      {brand.description || 'Không có'}
                    </p>
                  </div>

                  <div className='d-flex gap-3 mt-auto pt-3 border-top'>
                    <button
                      type='button'
                      className='btn btn-light border px-4 flex-grow-1 py-2 fw-semibold'
                      onClick={() => navigator('/admin/brands')}
                    >
                      Hủy bỏ
                    </button>

                    {!error && (
                      <button
                        type='button'
                        className='btn btn-danger px-4 flex-grow-1 py-2 fw-bold shadow-sm'
                        onClick={removeBrand}
                      >
                        <i className='bi bi-trash3-fill me-2'></i>
                        Vâng, xóa vĩnh viễn!
                      </button>
                    )}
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

export default BrandDelete
