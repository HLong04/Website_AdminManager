import { useEffect, useState } from 'react'
import AdminLayout from '../layout/AdminLayout'
import { useNavigate, useParams } from 'react-router-dom'
import './BrandForm.css'
import {
  createBrand,
  getBrandId,
  updateBrand,
  uploadLogo,
} from '../service/BrandService'

const BrandForm = () => {
  const { id } = useParams()
  const navigator = useNavigate()
  const [brand, setBrand] = useState({
    brandName: '',
    logo: '',
    description: '',
    status: '',
  })
  const [error, setError] = useState({
    brandName: '',
  })

  useEffect(() => {
    if (id) {
      getBrandId(id)
        .then((response) => {
          setBrand(response.data)
        })
        .catch((error) => {
          console.log(error)
        })
    }
  }, [id])

  const handleChange = (e) => {
    const { name, value, type, checked } = e.target
    setBrand({
      ...brand,
      [name]: type === 'checkbox' ? checked : value,
    })
  }

  const saveOrUpdateBrand = (e) => {
    e.preventDefault()
    if (validateForm()) {
      if (id) {
        updateBrand(id, brand)
          .then(() => {
            navigator('/admin/brands', {
              state: {
                message: 'Cập nhật thương hiệu thành công',
                type: 'success',
              },
            })
          })
          .catch((error) => console.error(error))
      } else {
        createBrand(brand)
          .then(() => {
            navigator('/admin/brands', {
              state: {
                message: 'Thêm thương hiệu thành công',
                type: 'success',
                resetPage: true,
              },
            })
          })
          .catch((error) => console.error(error))
      }
    }
  }

  const validateForm = () => {
    let isValid = true
    const errors = { ...error }
    if (brand.brandName.trim()) {
      errors.brandName = ''
    } else {
      errors.brandName = 'Tên thương hiệu không được để trống'
      isValid = false
    }
    setError(errors)
    return isValid
  }

  return (
    <AdminLayout>
      <div className='bf-topbar'>
        <div className='bf-topbar-left'>
          <button className='bf-back-btn' onClick={() => navigator(-1)}>
            <i className='bi bi-arrow-left'></i>
          </button>
          <h5 className='bf-page-title'>
            {id ? 'Cập nhật thương hiệu' : 'Thêm thương hiệu'}
          </h5>
        </div>
        <div className='bf-topbar-right'>
          <button className='bf-btn-save' onClick={saveOrUpdateBrand}>
            <i className='bi bi-save2-fill'></i>
            <span>{id ? 'Cập nhật' : 'Lưu'}</span>
          </button>
        </div>
      </div>

      <form id='brand-form' onSubmit={saveOrUpdateBrand}>
        <input type='hidden' id='brandID' name='brandID' value={id} />

        <div className='row g-4'>
          <div className='col-lg-8'>
            <div className='card shadow-sm border-0 mb-4'>
              <div className='card-header bg-white py-3'>
                <h6 className='fw-bold mb-0'>Thông tin thương hiệu</h6>
              </div>

              <div className='card-body p-4'>
                <div className='mb-3'>
                  <label htmlFor='brandName' className='form-label fw-medium'>
                    Tên thương hiệu <span className='text-danger'>*</span>
                  </label>

                  <input
                    type='text'
                    className='form-control'
                    id='brandName'
                    name='brandName'
                    value={brand.brandName}
                    onChange={handleChange}
                    required
                  />
                  <label
                    className='form-check-label fs-6 mt-1 ms-2'
                    htmlFor='status'
                  >
                    {brand.status ? 'Hoạt động' : 'Không hoạt động'}
                  </label>
                </div>

                <div className='mb-0'>
                  <label htmlFor='description' className='form-label fw-medium'>
                    Mô tả chi tiết
                  </label>
                  <textarea
                    className='form-control'
                    id='description'
                    rows='2'
                    name='description'
                    onChange={handleChange}
                    value={brand.description}
                  ></textarea>
                </div>
              </div>
            </div>
          </div>

          <div className='col-lg-4'>
            <div className='card shadow-sm border-0 mb-3'>
              <div className='card-body p-3'>
                <h6 className='fw-bold mb-3'>Trạng thái</h6>

                <div className='form-check form-switch fs-5'>
                  <input
                    className='form-check-input'
                    type='checkbox'
                    role='switch'
                    id='status'
                    name='status'
                    checked={brand.status}
                    onChange={handleChange}
                  />

                  <label
                    className='form-check-label fs-6 mt-1 ms-2'
                    htmlFor='status'
                  >
                    {brand.status ? 'Hoạt động' : 'Không hoạt động'}
                  </label>
                </div>

                <div className='form-text small mt-2'>
                  Tắt công tắc này sẽ tạm ẩn thương hiệu khỏi cửa hàng.
                </div>
              </div>
            </div>

            <div className='card shadow-sm border-0'>
              <div className='card-body p-4'>
                <h6 className='fw-bold mb-3'>Logo thương hiệu</h6>

                <div
                  className='text-center p-3 mb-1 border rounded bg-light d-flex align-items-center justify-content-center'
                  style={{
                    borderStyle: 'dashed',
                    minHeight: '100px',
                  }}
                >
                  {brand.logo && (
                    <img
                      type='file'
                      src={`http://localhost:8080/uploads/brands/${brand.logo}`}
                      className='img-fluid rounded'
                      alt='Preview'
                      style={{
                        maxHeight: '120px',
                        objectFit: 'contain',
                      }}
                    />
                  )}
                </div>
                <input
                  className='form-control form-control-sm'
                  type='file'
                  id='logo'
                  accept='image/*'
                  onChange={(e) => {
                    const file = e.target.files[0]
                    if (file) {
                      uploadLogo(file)
                        .then((response) => {
                          setBrand({ ...brand, logo: response.data })
                        })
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
      </form>
    </AdminLayout>
  )
}

export default BrandForm
