import { useEffect, useState } from 'react'
import AdminLayout from '../layout/AdminLayout'
import { useNavigate, useParams } from 'react-router-dom'
import {
  createProduct,
  getProductId,
  updateProduct,
  uploadPhoto,
} from '../service/ProductService'
import { SelectListBrands } from '../common/ListHelp'

const ProductForm = () => {
  const { id } = useParams()
  const navigator = useNavigate()

  const [product, setProduct] = useState({
    productName: '',
    description: '',
    brandId: 0,
    photo: '',
    price: '',
    quantity: '',
    isActive: true,
  })
  const [success, setSuccess] = useState()
  const [error, setError] = useState({
    productName: '',
    photo: '',
    brandId: '',
    price: '',
    quantity: '',
  })

  useEffect(() => {
    if (id) {
      getProductId(id)
        .then((response) => {
          const data = response.data
          setProduct({
            ...data,
            brandId: data.brand?.brandId || 0,
          })
        })
        .catch((error) => console.log(error))
    }
  }, [id])

  const handleChange = (e) => {
    const { name, value } = e.target

    let parsedValue = value
    if (name === 'brandId') parsedValue = parseInt(value) || 0
    else if (name === 'quantity')
      parsedValue = value === '' ? '' : parseInt(value)
    else if (name === 'price')
      parsedValue = value === '' ? '' : parseFloat(value)

    setProduct({ ...product, [name]: parsedValue })
  }

  const SaveOrUpdateProduct = () => {
    if (validateForm()) {
      if (id) {
        updateProduct(id, product)
          .then(() => {
            setSuccess('Cập nhật product thành công')
            navigator(-1)
          })
          .catch((error) => console.error(error))
      } else {
        createProduct(product)
          .then(() =>
            navigator('/admin/products', {
              state: {
                message: 'Thêm sản phẩm thành công!',
                type: 'success',
              },
            }),
          )
          .catch((error) => console.error(error))
      }
    }
  }

  const validateForm = () => {
    let isValid = true
    const errors = { ...error }

    if (!product.productName.trim()) {
      errors.productName = 'Tên sản phẩm không được để trống'
      isValid = false
    } else errors.productName = ''

    if (!product.photo.trim()) {
      errors.photo = 'Ảnh không được để trống'
      isValid = false
    } else errors.photo = ''

    if (!product.brandId || product.brandId === 0) {
      errors.brandId = 'Hãy chọn thương hiệu'
      isValid = false
    } else errors.brandId = ''

    if (!product.price || product.price <= 0) {
      errors.price = 'Giá không được để trống và phải lớn hơn 0'
      isValid = false
    } else errors.price = ''

    if (product.quantity <= 0) {
      errors.quantity = 'Số lượng phải lớn hơn 0'
      isValid = false
    } else errors.quantity = ''

    setError(errors)
    return isValid
  }

  return (
    <AdminLayout>
      {success && (
        <div className='alert alert-success border-0 d-flex align-items-center mb-4'>
          <i className='bi bi-check-circle-fill me-2 fs-5'></i>
          {success}
        </div>
      )}

      <div className='bf-topbar'>
        <div className='bf-topbar-left'>
          <button className='bf-back-btn' onClick={() => navigator(-1)}>
            <i className='bi bi-arrow-left'></i>
          </button>
          <h5 className='bf-page-title'>
            {id ? 'Cập nhật sản phẩm' : 'Thêm sản phẩm'}
          </h5>
        </div>
        <div className='bf-topbar-right'>
          <button className='bf-btn-save' onClick={SaveOrUpdateProduct}>
            <i className='bi bi-save2-fill'></i>
            <span>{id ? 'Cập nhật' : 'Lưu'}</span>
          </button>
        </div>
      </div>

      <form id='product-form'>
        <input
          type='hidden'
          id='productID'
          name='productID'
          value={product.productId}
        />

        <div className='row g-4'>
          <div className='col-lg-8'>
            <div className='card shadow-sm border-0 mb-4'>
              <div className='card-header bg-white py-3'>
                <h6 className='fw-bold mb-0'>Thông tin chung</h6>
              </div>

              <div className='card-body p-4'>
                <div className='mb-3'>
                  <label htmlFor='productName' className='form-label fw-medium'>
                    Tên sản phẩm <span className='text-danger'>*</span>
                  </label>

                  <input
                    type='text'
                    className={`form-control ${error.productName ? 'is-invalid' : ''}`}
                    id='productName'
                    value={product.productName}
                    onChange={handleChange}
                    name='productName'
                    placeholder='Nhập tên sản phẩm...'
                    required
                  />
                  {error.productName && (
                    <div className='invalid-feedback'>{error.productName}</div>
                  )}
                </div>

                <div className='mb-0'>
                  <label htmlFor='description' className='form-label fw-medium'>
                    Mô tả sản phẩm
                  </label>

                  <textarea
                    className='form-control'
                    id='description'
                    rows='3'
                    name='description'
                    value={product.description}
                    onChange={handleChange}
                    placeholder='Nhập mô tả sản phẩm...'
                  ></textarea>
                </div>
              </div>
            </div>

            <div className='card shadow-sm border-0'>
              <div className='card-header bg-white py-3'>
                <h6 className='fw-bold mb-0'>Giá & Tồn kho</h6>
              </div>

              <div className='card-body p-4'>
                <div className='row g-3'>
                  <div className='col-6'>
                    <label htmlFor='price' className='form-label fw-medium'>
                      Giá bán ($) <span className='text-danger'>*</span>
                    </label>

                    <div className='input-group'>
                      <span className='input-group-text bg-light'>$</span>

                      <input
                        type='number'
                        className={`form-control ${error.price ? 'is-invalid' : ''}`}
                        id='price'
                        name='price'
                        value={product.price}
                        onChange={handleChange}
                        step='0.01'
                        min='0'
                        placeholder='0.00'
                      />
                      {error.price && (
                        <div className='invalid-feedback'>{error.price}</div>
                      )}
                    </div>
                  </div>

                  <div className='col-6'>
                    <label htmlFor='quantity' className='form-label fw-medium'>
                      Số lượng trong kho <span className='text-danger'>*</span>
                    </label>

                    <input
                      type='number'
                      className={`form-control ${error.quantity ? 'is-invalid' : ''}`}
                      id='quantity'
                      name='quantity'
                      value={product.quantity}
                      onChange={handleChange}
                      min='0'
                      placeholder='0'
                      required
                    />
                    {error.quantity && (
                      <div className='invalid-feedback'>{error.quantity}</div>
                    )}
                  </div>
                </div>
              </div>
            </div>
          </div>

          <div className='col-lg-4'>
            <div className='card shadow-sm border-0'>
              <div className='card-body p-4'>
                {/* Trạng thái */}
                <h6 className='fw-bold mb-3'>Trạng thái</h6>
                <div className='form-check form-switch fs-5 mb-4'>
                  <input
                    className='form-check-input'
                    type='checkbox'
                    role='switch'
                    id='isActive'
                    checked={product.isActive}
                    onChange={(e) =>
                      setProduct({ ...product, isActive: e.target.checked })
                    }
                  />
                  <label
                    className='form-check-label fs-6 mt-1 ms-2'
                    htmlFor='isActive'
                  >
                    Kích hoạt (Đang bán)
                  </label>
                </div>

                {/* Phân loại */}
                <div className='border-top pt-3 mb-4'>
                  <h6 className='fw-bold mb-3'>Phân loại</h6>
                  <label htmlFor='brand' className='form-label fw-medium'>
                    Thương hiệu <span className='text-danger'>*</span>
                  </label>
                  {error.brandId && (
                    <div className='invalid-feedback d-block'>
                      {error.brandId}
                    </div>
                  )}
                  <SelectListBrands
                    key={product.brandId}
                    value={product.brandId}
                    onChange={handleChange}
                  />
                </div>
                {/* Hình ảnh */}
                <div className='border-top pt-3'>
                  <h6 className='fw-bold mb-3'>Hình ảnh sản phẩm</h6>
                  <div
                    className='text-center p-3 mb-3 border rounded bg-light'
                    style={{ borderStyle: 'dashed' }}
                  >
                    {product.photo ? (
                      <img
                        src={`http://localhost:8080/uploads/products/${product.photo}`}
                        className='img-fluid rounded shadow-sm'
                        style={{ maxHeight: '200px', objectFit: 'cover' }}
                      />
                    ) : (
                      <div className='text-muted small py-3'>
                        <i className='bi bi-image fs-3 d-block mb-1'></i>
                        Chưa có hình ảnh
                      </div>
                    )}
                  </div>
                  <input
                    className='form-control form-control-sm'
                    type='file'
                    accept='image/*'
                    onChange={(e) => {
                      const file = e.target.files[0]
                      if (file) {
                        uploadPhoto(file)
                          .then((response) =>
                            setProduct({ ...product, photo: response.data }),
                          )
                          .catch((error) => console.log(error))
                      }
                    }}
                  />
                  <div className='form-text small mt-2'>
                    Định dạng: JPG, PNG, WEBP.
                  </div>
                </div>
              </div>
            </div>
          </div>
        </div>
      </form>
    </AdminLayout>
  )
}

export default ProductForm
