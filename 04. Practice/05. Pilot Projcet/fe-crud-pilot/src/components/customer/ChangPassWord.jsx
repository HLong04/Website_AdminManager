import { useNavigate, useParams } from 'react-router-dom'
import AdminLayout from '../layout/AdminLayout'
import { useEffect, useState } from 'react'
import { changePassword, getCustomerId } from '../service/CustomerService'

const ChangePassword = () => {
  const { id } = useParams()
  const [customerInfo, setCustomerInfo] = useState(null)
  const [customer, setCustomer] = useState({
    oldPassword: '',
    newPassword: '',
    confirmPassword: '',
  })
  const [success, setSuccess] = useState('')

  const [error, setError] = useState({
    oldPassword: '',
    newPassword: '',
    confirmPassword: '',
  })
  const navigator = useNavigate()

  useEffect(() => {
    getCustomerId(id)
      .then((response) => {
        setCustomerInfo(response.data)
      })
      .catch((error) => console.log(error))
  }, [id])

  const changePasswordCustomer = () => {
    if (validateForm()) {
      changePassword(id, customer)
        .then(() => {
          setSuccess('Cập nhật mật khẩu thành công!')
          setCustomer({ oldPassword: '', newPassword: '', confirmPassword: '' })
        })
        .catch((error) => console.log(error))
    }
  }

  const handleChange = (e) => {
    const { name, value } = e.target
    setCustomer({
      ...customer,
      [name]: value,
    })
  }

  const validateForm = () => {
    let isValid = true
    const errors = { ...error }

    if (!customer.oldPassword.trim()) {
      errors.oldPassword = 'Mật khẩu cũ không được để trống'
      isValid = false
    } else errors.oldPassword = ''

    if (!customer.newPassword.trim()) {
      errors.newPassword = 'Mật khẩu mới không được để trống'
      isValid = false
    } else errors.newPassword = ''

    if (!customer.confirmPassword.trim()) {
      errors.confirmPassword = 'Vui lòng xác nhận mật khẩu mới'
      isValid = false
    } else if (customer.confirmPassword !== customer.newPassword) {
      errors.confirmPassword = 'Mật khẩu xác nhận không khớp'
      isValid = false
    } else errors.confirmPassword = ''

    setError(errors)
    return isValid
  }

  if (!customerInfo) return <AdminLayout>Đang tải...</AdminLayout>

  return (
    <AdminLayout>
      {success && (
        <div className='alert alert-success border-0 d-flex align-items-center mb-4'>
          <i className='bi bi-check-circle-fill me-2 fs-5'></i>
          {success}
        </div>
      )}
      <div className='row g-4'>
        <div className='col-lg-4'>
          <div className='card shadow-sm border-0 text-center'>
            <div className='card-body p-4'>
              <h5 className='fw-bold mb-1'>{customerInfo.accountName}</h5>
              <p className='text-muted small mb-3'>{customerInfo.email}</p>

              <span className='badge bg-primary-subtle text-primary border border-primary-subtle px-3 py-2 rounded-pill mb-3'>
                Quyền: {customerInfo.role}
              </span>

              <hr className='text-secondary opacity-25' />
            </div>
          </div>
        </div>

        <div className='col-lg-8'>
          <div className='card shadow-sm border-0'>
            <div className='card-header bg-white py-3'>
              <h6 className='fw-bold mb-0'>Cập nhật mật khẩu</h6>
            </div>

            <div className='card-body p-4'>
              <form>
                <div className='mb-4'>
                  <label
                    htmlFor='currentPassword'
                    className='form-label fw-medium small text-secondary'
                  >
                    Mật khẩu hiện tại <span className='text-danger'>*</span>
                  </label>
                  <div className='input-group'>
                    <span className='input-group-text bg-light text-muted'>
                      <i className='bi bi-key'></i>
                    </span>
                    <input
                      type='password'
                      className={`form-control ${error.oldPassword ? 'is-invalid' : ''}`}
                      id='currentPassword'
                      name='oldPassword'
                      value={customer.oldPassword}
                      onChange={handleChange}
                      placeholder='Nhập mật khẩu đang sử dụng...'
                      // required
                    />
                    {error.oldPassword && (
                      <div className='invalid-feedback'>
                        {error.oldPassword}
                      </div>
                    )}
                  </div>
                </div>

                <div className='mb-3'>
                  <label
                    htmlFor='newPassword'
                    className='form-label fw-medium small text-secondary'
                  >
                    Mật khẩu mới <span className='text-danger'>*</span>
                  </label>
                  <div className='input-group'>
                    <span className='input-group-text bg-light text-muted'>
                      <i className='bi bi-lock'></i>
                    </span>
                    <input
                      type='password'
                      className={`form-control ${error.newPassword ? 'is-invalid' : ''}`}
                      id='newPassword'
                      name='newPassword'
                      onChange={handleChange}
                      value={customer.newPassword}
                      placeholder='Nhập mật khẩu mới...'
                    />
                    {error.newPassword && (
                      <div className='invalid-feedback'>
                        {error.newPassword}
                      </div>
                    )}
                  </div>
                  <div className='form-text small mt-2'>
                    Mật khẩu phải dài ít nhất 8 ký tự, bao gồm chữ cái và số.
                  </div>
                </div>

                <div className='mb-4'>
                  <label
                    htmlFor='confirmPassword'
                    className='form-label fw-medium small text-secondary'
                  >
                    Xác nhận mật khẩu mới <span className='text-danger'>*</span>
                  </label>
                  <div className='input-group'>
                    <span className='input-group-text bg-light text-muted'>
                      <i className='bi bi-lock-fill'></i>
                    </span>
                    <input
                      type='password'
                      className={`form-control ${error.confirmPassword ? 'is-invalid' : ''}`}
                      id='confirmPassword'
                      name='confirmPassword'
                      onChange={handleChange}
                      value={customer.confirmPassword}
                      placeholder='Nhập lại mật khẩu mới...'
                      // required
                    />
                    {error.confirmPassword && (
                      <div className='invalid-feedback'>
                        {error.confirmPassword}
                      </div>
                    )}
                  </div>
                </div>

                <hr className='text-secondary opacity-25 mb-4' />

                {/* NÚT LƯU */}
                <div className='d-flex justify-content-end gap-2'>
                  <button
                    type='button'
                    className='btn btn-light border px-4'
                    onClick={() => navigator('/admin/customers')}
                  >
                    Hủy bỏ
                  </button>
                  <button
                    type='button'
                    className='btn btn-primary px-4 shadow-sm'
                    onClick={changePasswordCustomer}
                  >
                    <i className='bi bi-check2-circle me-2'></i>
                    Cập nhật mật khẩu
                  </button>
                </div>
              </form>
            </div>
          </div>
        </div>
      </div>
    </AdminLayout>
  )
}

export default ChangePassword
