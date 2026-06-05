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
import { useFileUpload } from '../hook/useFileUpload'
import StatusConfirm from '../common/StatusConfirm'

const BrandForm = () => {
  const { id } = useParams()
  const navigator = useNavigate()
  const [showModal, setShowModal] = useState(false)
<<<<<<< HEAD

  // SỬA CHỖ 1: Thêm 1 biến để nhớ trạng thái lúc mới tải trang về
  const [originalStatus, setOriginalStatus] = useState(false)

=======
>>>>>>> 05b3a758ec56bec24ee82d4dca47dfed220166e9
  const [brand, setBrand] = useState({
    brandName: '',
    logo: '',
    description: '',
    status: false,
  })
  const [error, setError] = useState({
    brandName: '',
    logo: '',
  })
  const [serverError, setServerError] = useState('')

  useEffect(() => {
    if (id) {
      getBrandId(id)
        .then((response) => {
          setBrand(response.data)
          // SỬA CHỖ 2: Lưu lại trạng thái gốc vào biến
          setOriginalStatus(response.data.status)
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

  // Giữ nguyên hoàn toàn hàm lưu của bạn, chỉ thêm tắt Modal
  const saveOrUpdateBrand = (e) => {
    if (e) e.preventDefault() // Sửa nhẹ để lỡ không truyền e cũng không lỗi
    setShowModal(false) // Đóng modal sau khi nhấn Xác nhận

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
          .catch((error) => {
            setServerError(error.response?.data?.message)
            console.error(error)
          })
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
          .catch((error) => {
            setServerError(error.response?.data?.message)
            console.error(error)
          })
      }
    }
  }

  // SỬA CHỖ 3: Tạo 1 hàm nhỏ chặn ở nút Lưu
  const handleCheckBeforeSave = (e) => {
    e.preventDefault()
    if (!validateForm()) return

    // Chỉ bật Modal hỏi han NẾU là trang cập nhật VÀ trạng thái bị thay đổi
    if (id && brand.status !== originalStatus) {
      setShowModal(true)
    } else {
      // Còn lại thì lưu thẳng luôn, bỏ qua hỏi han
      saveOrUpdateBrand(null)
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
    if (!isValidFile) {
      errors.logo = 'Đây không phải file ảnh!'
      isValid = false
    } else if (!brand.logo) {
      errors.logo = 'Vui lòng chọn logo!'
      isValid = false
    } else {
      errors.logo = ''
    }
    setError(errors)
    return isValid
  }

  const { previewImage, isValidFile, handleFileChange, removeImage } =
    useFileUpload('logo', setError, error)

  return (
    <AdminLayout>
      {showModal && (
        <StatusConfirm
          title='Xác nhận cập nhật trạng thái thương hiệu'
          brandName={brand.brandName}
          currentStatus={brand.status}
          onConfirm={saveOrUpdateBrand}
          onClose={() => setShowModal(false)}
        />
      )}
      <div className='bf-topbar'>
        <div className='bf-topbar-left'>
<<<<<<< HEAD
          <button
            type='button'
            className='bf-back-btn'
            onClick={() => navigator(-1)}
          >
=======
          <button className='bf-back-btn' onClick={() => navigator(-1)}>
>>>>>>> 05b3a758ec56bec24ee82d4dca47dfed220166e9
            <i className='bi bi-arrow-left'></i>
          </button>
          <h5 className='bf-page-title'>
            {id ? 'Cập nhật thương hiệu' : 'Thêm thương hiệu'}
          </h5>
        </div>
        <div className='bf-topbar-right'>
<<<<<<< HEAD
          {/* Gắn hàm check mới vào nút Lưu */}
          <button
            type='button'
            className='bf-btn-save'
            onClick={handleCheckBeforeSave}
          >
=======
          <button className='bf-btn-save' onClick={() => setShowModal(true)}>
>>>>>>> 05b3a758ec56bec24ee82d4dca47dfed220166e9
            <i className='bi bi-save2-fill'></i>
            <span>{id ? 'Cập nhật' : 'Lưu'}</span>
          </button>
        </div>
      </div>

      <form id='brand-form'>
<<<<<<< HEAD
        {/* Nội dung form HTML giữ nguyên 100% không đổi */}
        <input type='hidden' id='brandID' name='brandID' value={id || ''} />
=======
        <input type='hidden' id='brandID' name='brandID' value={id} />
>>>>>>> 05b3a758ec56bec24ee82d4dca47dfed220166e9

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
                  />
                  {error.brandName && (
                    <div className='invalid-feedback d-block'>
                      {error.brandName}
                    </div>
                  )}
                  {serverError && (
                    <div className='invalid-feedback d-block'>
                      {serverError}
                    </div>
                  )}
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
                  style={{ borderStyle: 'dashed', minHeight: '100px' }}
                >
                  {(previewImage || brand.logo) && (
                    <div className='logo-preview-wrapper'>
                      <img
                        src={
                          previewImage ||
                          `http://localhost:8080/uploads/brands/${brand.logo}`
                        }
                        className='img-fluid rounded'
                        alt='Preview'
                        style={{ maxHeight: '120px', objectFit: 'contain' }}
                      />
                      {previewImage && (
                        <span
                          className='logo-remove-btn'
                          onClick={() =>
                            removeImage('logo', () =>
                              setBrand({ ...brand, logo: '' }),
                            )
                          }
                        >
                          ×
                        </span>
                      )}
                    </div>
                  )}
                </div>
                <input
                  className='form-control form-control-sm'
                  type='file'
                  id='logo'
                  accept='image/*'
                  onChange={(e) =>
                    handleFileChange(e, uploadLogo, (data) =>
                      setBrand({ ...brand, logo: data }),
                    )
                  }
                />
                {error.logo && (
                  <div className='invalid-feedback d-block'>{error.logo}</div>
                )}
                <div className='form-text small mt-2'>Định dạng file ảnh</div>
              </div>
            </div>
          </div>
        </div>
      </form>
    </AdminLayout>
  )
}

export default BrandForm
