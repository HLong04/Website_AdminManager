import { useNavigate, useParams } from 'react-router-dom'
import AdminLayout from '../layout/AdminLayout'
import { useEffect, useState } from 'react'
import { deleteProduct, getProductId } from '../service/ProductService'

const ProductDelete = () => {
  const { id } = useParams()
  const navigator = useNavigate()
  const [product, setProduct] = useState(null)

  useEffect(() => {
    getProductId(id)
      .then((response) => setProduct(response.data))
      .catch((error) => console.log(error))
  }, [id])

  const removeProduct = () => {
    deleteProduct(id)
      .then(() =>
        navigator('/admin/products', {
          state: { message: 'Xóa sản phẩm thành công!', type: 'success' },
        }),
      )
      .catch((error) => console.log(error))
  }

  if (!product) return <AdminLayout>Đang tải...</AdminLayout>

  return (
    <AdminLayout>
      <div className='row justify-content-center'>
        <div className='col-lg-10'>
          <div
            className='alert alert-danger border-0 shadow-sm mb-4 d-flex align-items-center'
            role='alert'
          >
            <i className='bi bi-exclamation-triangle-fill fs-3 me-3'></i>
            <div>
              <h5 className='alert-heading fw-bold mb-1'>
                Cảnh báo: Hành động không thể hoàn tác!
              </h5>
              <p className='mb-0'>
                Bạn đang yêu cầu xóa vĩnh viễn sản phẩm này khỏi hệ thống. Mọi
                dữ liệu liên quan sẽ bị mất.
              </p>
            </div>
          </div>

          <div className='card shadow-sm border-0 overflow-hidden'>
            <div className='row g-0'>
              <div className='col-md-4 bg-light d-flex align-items-center justify-content-center p-4'>
                <img
                  src={`http://localhost:8080/uploads/products/${product.photo}`}
                  className='img-fluid rounded shadow-sm'
                  alt={product.productName}
                  style={{ maxHeight: '300px', objectFit: 'contain' }}
                />
              </div>

              <div className='col-md-8'>
                <div className='card-body p-4'>
                  <div className='d-flex justify-content-between align-items-start mb-2'>
                    <span className='badge bg-light text-dark border'>
                      {product.brandId}
                    </span>
                    <span
                      className={`badge ${product.isActive ? 'bg-success-subtle text-success' : 'bg-danger-subtle text-danger'}`}
                    >
                      {product.isActive
                        ? 'Đang kinh doanh'
                        : 'Ngừng kinh doanh'}
                    </span>
                  </div>

                  <h2 className='fw-bold text-dark mb-3'>{product.name}</h2>

                  <div className='row mb-4'>
                    <div className='col-sm-6'>
                      <p className='text-muted mb-1 small uppercase fw-semibold'>
                        Mã sản phẩm (ID)
                      </p>
                      <p className='fw-bold'>#{product.productId}</p>
                    </div>
                    <div className='col-sm-6'>
                      <p className='text-muted mb-1 small uppercase fw-semibold'>
                        Giá bán hiện tại
                      </p>
                      <p className='fw-bold text-danger fs-4'>
                        ${product.price.toLocaleString()}
                      </p>
                    </div>
                    <div className='col-sm-6 mt-3'>
                      <p className='text-muted mb-1 small uppercase fw-semibold'>
                        Số lượng trong kho
                      </p>
                      <p className='fw-bold text-primary'>
                        {product.quantity} chiếc
                      </p>
                    </div>
                  </div>

                  <hr className='text-secondary opacity-25' />

                  <div className='mb-4'>
                    <p className='text-muted mb-2 small uppercase fw-semibold'>
                      Mô tả tóm tắt
                    </p>
                    <p className='text-dark small'>{product.description}</p>
                  </div>

                  <div className='d-flex gap-3'>
                    <button
                      type='button'
                      className='btn btn-light border px-4 flex-grow-1 py-2 fw-semibold'
                      onClick={() => navigator('/admin/products')}
                    >
                      Hủy bỏ
                    </button>
                    <button
                      type='button'
                      className='btn btn-danger px-4 flex-grow-1 py-2 fw-bold shadow-sm'
                      onClick={removeProduct}
                    >
                      <i className='bi bi-trash3-fill me-2'></i>
                      Xác nhận Xóa vĩnh viễn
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

export default ProductDelete
