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
import { useFileUpload } from '../hook/useFileUpload'
import '../brand/BrandForm.css'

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
  const [error, setError] = useState({
    productName: '',
    photo: '',
    brandId: '',
    price: '',
    quantity: '',
  })
  const [serverError, setServerError] = useState('')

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
            navigator('/admin/products', {
              state: {
                message: 'Cập nhật sản phẩm thành công',
                type: 'success',
              },
            })
          })
          .catch((error) => {
            setServerError(error.response?.data?.message)
            console.error(error)
          })
      } else {
        createProduct(product)
          .then(() =>
            navigator('/admin/products', {
              state: {
                message: 'Thêm sản phẩm thành công!',
                type: 'success',
                resetPage: true,
              },
            }),
          )
          .catch((error) => {
            setServerError(error.response?.data?.message)
            console.error(error)
          })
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

    if (!isValidFile) {
      errors.photo = 'Đây không phải file ảnh!'
      isValid = false
    } else if (!product.photo) {
      errors.photo = 'Vui lòng chọn ảnh!'
      isValid = false
    }

    if (!product.brandId || product.brandId === 0) {
      errors.brandId = 'Hãy chọn thương hiệu'
      isValid = false
    } else errors.brandId = ''

    if (!product.price && product.price !== 0) {
      errors.price = 'Giá không được để trống'
      isValid = false
    } else errors.price = ''

    if (!product.quantity && product.quantity !== 0) {
      errors.quantity = 'Số lượng không được để trống'
      isValid = false
    } else if (product.quantity <= 0) {
      errors.quantity = 'Số lượng phải lớn hơn 0'
      isValid = false
    } else errors.quantity = ''

    setError(errors)
    return isValid
  }

  const { previewImage, isValidFile, handleFileChange, removeImage } =
    useFileUpload('photo', setError, error)

  return (
    <AdminLayout>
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

                  {serverError && (
                    <div className='invalid-feedback d-block'>
                      {serverError}
                    </div>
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
                <div className='border-top pt-3'>
                  <h6 className='fw-bold mb-3'>
                    Hình ảnh sản phẩm <span className='text-danger'>*</span>
                  </h6>
                  <div
                    className='text-center p-3 mb-3 border rounded bg-light'
                    style={{ borderStyle: 'dashed' }}
                  >
                    {previewImage || product.photo ? (
                      <div className='logo-preview-wrapper'>
                        <img
                          src={
                            previewImage ||
                            `http://localhost:8080/uploads/products/${product.photo}`
                          }
                          className='img-fluid rounded shadow-sm'
                          style={{ maxHeight: '200px', objectFit: 'cover' }}
                        />
                        {previewImage && (
                          <span
                            className='logo-remove-btn'
                            onClick={() =>
                              removeImage('photo', () =>
                                setProduct({ ...product, photo: '' }),
                              )
                            }
                          >
                            ×
                          </span>
                        )}
                      </div>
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
                    id='photo'
                    accept='image/*'
                    onChange={(e) =>
                      handleFileChange(e, uploadPhoto, (data) =>
                        setProduct({ ...product, photo: data }),
                      )
                    }
                  />
                  {error.photo && (
                    <div className='invalid-feedback d-block'>
                      {error.photo}
                    </div>
                  )}
                  <div className='form-text small mt-2'>Định dạng file ảnh</div>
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
