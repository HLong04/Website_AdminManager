import { useEffect, useState } from 'react'
import AdminLayout from '../layout/AdminLayout'
import { changePassword, getCustomerId } from '../service/CustomerService'
import { useNavigate } from 'react-router-dom'

const AdminChangePassword = () => {
  const id = localStorage.getItem('accountId')
  const [profile, setProfile] = useState(null)
  const [password, setPassword] = useState({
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
        setProfile(response.data)
      })
      .catch((error) => console.log(error))
  }, [])

  const changePasswordAdmin = () => {
    if (validateForm()) {
      const id = localStorage.getItem('accountId')
      changePassword(id, password)
        .then(() => {
          setSuccess('Cập nhật mật khẩu thành công!')
          setPassword({ oldPassword: '', newPassword: '', confirmPassword: '' })
        })
        .catch((error) => {
          console.log(error)
        })
    }
  }

  const handleChange = (e) => {
    const { name, value } = e.target
    setPassword({
      ...password,
      [name]: value,
    })
  }
  const validateForm = () => {
    let isValid = true
    const errors = { ...error }

    if (!password.oldPassword.trim()) {
      errors.oldPassword = 'Mật khẩu cũ không được để trống'
      isValid = false
    } else errors.oldPassword = ''

    if (!password.newPassword.trim()) {
      errors.newPassword = 'Mật khẩu mới không được để trống'
      isValid = false
    } else errors.newPassword = ''

    if (!password.confirmPassword.trim()) {
      errors.confirmPassword = 'Vui lòng xác nhận mật khẩu mới'
      isValid = false
    } else if (password.confirmPassword !== password.newPassword) {
      errors.confirmPassword = 'Mật khẩu xác nhận không khớp'
      isValid = false
    } else errors.confirmPassword = ''

    setError(errors)
    return isValid
  }

  if (!profile) return <AdminLayout>Đang tải...</AdminLayout>

  return (
    <AdminLayout>
      {success && (
        <div className='alert alert-success border-0 d-flex align-items-center mb-4'>
          <i className='bi bi-check-circle-fill me-2 fs-5'></i>
          {success}
        </div>
      )}
      {/* HEADER */}
      <div className='mb-4'>
        <h3 className='fw-bold text-dark mb-1'> Thiết lập bảo mật</h3>
        <p className='text-muted'>
          Thay đổi mật khẩu định kỳ để bảo vệ quyền quản trị hệ thống.
        </p>
      </div>

      <div className='row g-4'>
        <div className='col-lg-4'>
          <div className='card shadow-sm border-0 overflow-hidden'>
            <div className='bg-primary' style={{ height: '80px' }}></div>
            <div className='card-body pt-0 text-center'>
              <div style={{ marginTop: '-40px' }}></div>
              <h5 className='fw-bold mt-3 mb-1'>{profile.accountName}</h5>
              <p className='text-secondary small mb-3'>
                @{profile.contactName}
              </p>

              <div className='d-inline-block px-3 py-1 rounded-pill bg-danger-subtle text-danger small fw-bold border border-danger-subtle mb-3'>
                <i className='bi bi-shield-check me-1'></i> {profile.role}
              </div>

              <div className='text-start mt-3 p-3 bg-light rounded'>
                <div className='d-flex align-items-center mb-2 small'>
                  <i className='bi bi-envelope text-muted me-2'></i>
                  <span>{profile.email}</span>
                </div>
              </div>
            </div>
          </div>
        </div>

        <div className='col-lg-8'>
          <div className='card shadow-sm border-0'>
            <div className='card-header bg-white py-3 border-bottom'>
              <h6 className='fw-bold mb-0 text-primary'>
                Cập nhật mật khẩu cá nhân
              </h6>
            </div>

            <div className='card-body p-4'>
              <form>
                {/* 1. Mật khẩu cũ */}
                <div className='mb-4'>
                  <label className='form-label fw-bold small text-uppercase text-secondary'>
                    Mật khẩu hiện tại
                  </label>
                  <div className='input-group'>
                    <span className='input-group-text bg-light border-end-0'>
                      <i className='bi bi-key-fill text-muted'></i>
                    </span>
                    <input
                      type='password'
                      name='oldPassword'
                      value={password.oldPassword}
                      onChange={handleChange}
                      className={`form-control border-start-0 ps-0 ${error.oldPassword ? 'is-invalid' : ''}`}
                      placeholder='Xác thực mật khẩu cũ...'
                    />
                    {error.oldPassword && (
                      <div className='invalid-feedback d-block'>
                        {error.oldPassword}
                      </div>
                    )}
                  </div>
                </div>

                <div className='row'>
                  {/* 2. Mật khẩu mới */}
                  <div className='col-md-6 mb-4'>
                    <label className='form-label fw-bold small text-uppercase text-secondary'>
                      Mật khẩu mới
                    </label>
                    <div className='input-group'>
                      <span className='input-group-text bg-light border-end-0'>
                        <i className='bi bi-lock-fill text-muted'></i>
                      </span>
                      <input
                        type='password'
                        name='newPassword'
                        value={password.newPassword}
                        onChange={handleChange}
                        className={`form-control border-start-0 ps-0 ${error.newPassword ? 'is-invalid' : ''}`}
                        placeholder='Tối thiểu 6 ký tự...'
                      />
                      {error.newPassword && (
                        <div className='invalid-feedback d-block'>
                          {error.newPassword}
                        </div>
                      )}
                    </div>
                  </div>

                  {/* 3. Nhập lại mật khẩu mới */}
                  <div className='col-md-6 mb-4'>
                    <label className='form-label fw-bold small text-uppercase text-secondary'>
                      Xác nhận lại
                    </label>
                    <div className='input-group'>
                      <span className='input-group-text bg-light border-end-0'>
                        <i className='bi bi-check-all text-muted'></i>
                      </span>
                      <input
                        type='password'
                        name='confirmPassword'
                        value={password.confirmPassword}
                        onChange={handleChange}
                        className={`form-control border-start-0 ps-0 ${error.confirmPassword ? 'is-invalid' : ''}`}
                        placeholder='Trùng khớp với ô bên...'
                      />
                      {error.confirmPassword && (
                        <div className='invalid-feedback d-block'>
                          {error.confirmPassword}
                        </div>
                      )}
                    </div>
                  </div>
                </div>

                {/* Ghi chú bảo mật */}
                <div className='alert alert-warning border-0 small d-flex align-items-center'>
                  <i className='bi bi-info-circle-fill me-2 fs-5'></i>
                  <div>
                    Mật khẩu mạnh nên bao gồm chữ hoa, chữ thường, số và ký tự
                    đặc biệt (ví dụ: @, #, $).
                  </div>
                </div>

                <div className='d-flex justify-content-end gap-2 mt-4 pt-3 border-top'>
                  <button
                    className='btn btn-light border px-4'
                    onClick={() => navigator('/admin')}
                  >
                    Hủy bỏ
                  </button>
                  <button
                    type='button'
                    className='btn btn-primary px-5 shadow-sm'
                    onClick={changePasswordAdmin}
                  >
                    <i className='bi bi-save2 me-2'></i>
                    Lưu mật khẩu mới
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

export default AdminChangePassword
