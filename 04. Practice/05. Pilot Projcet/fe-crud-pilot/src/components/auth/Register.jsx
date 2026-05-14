import { Link, useNavigate } from 'react-router-dom'
import './register.css'
import { useState } from 'react'
import { createCustomer } from '../service/CustomerService'

const Register = () => {
  const [account, setAccount] = useState({
    accountName: '',
    contactName: '',
    password: '',
    confirmPassword: '',
    email: '',
    phone: '',
    address: '',
  })

  const [error, setError] = useState({
    accountName: '',
    contactName: '',
    password: '',
    confirmPassword: '',
    email: '',
    phone: '',
  })

  const handleChange = (e) => {
    const { name, value } = e.target
    setAccount({ ...account, [name]: value })
    setError({ ...error, [name]: '' })
  }

  const navigator = useNavigate()

  const createAccount = () => {
    console.log('button đã được kích hoạt')
    if (validateForm()) {
      createCustomer(account)
        .then(() => {
          navigator('/login')
        })
        .catch((error) => console.log(error))
    }
  }

  const validateForm = () => {
    let isValid = true
    const errors = { ...error }

    if (!account.accountName.trim()) {
      errors.accountName = 'Họ tên không được để trống'
      isValid = false
    } else errors.accountName = ''

    if (!account.contactName.trim()) {
      errors.contactName = 'Tên đăng nhập không được để trống'
      isValid = false
    } else errors.contactName = ''

    if (!account.password.trim()) {
      errors.password = 'Mật khẩu không được để trống'
      isValid = false
    } else errors.password = ''

    if (!account.confirmPassword.trim()) {
      errors.confirmPassword = 'Vui lòng xác nhận mật khẩu'
      isValid = false
    } else if (account.confirmPassword !== account.password) {
      errors.confirmPassword = 'Mật khẩu xác nhận không khớp'
      isValid = false
    } else errors.confirmPassword = ''

    const emailRegex = /^[^\s@]+@[^\s@]+\.[^\s@]+$/
    if (!account.email.trim()) {
      errors.email = 'Email không được để trống'
      isValid = false
    } else if (!emailRegex.test(account.email)) {
      errors.email = 'Email không đúng định dạng (vd: abc@gmail.com)'
      isValid = false
    } else errors.email = ''

    const vnf_regex = /((09|03|07|08|05)+([0-9]{8})\b)/g
    if (!account.phone.trim()) {
      errors.phone = 'Số điện thoại không được để trống'
      isValid = false
    } else if (!vnf_regex.test(account.phone)) {
      errors.phone = 'Số điện thoại không đúng định dạng (vd: 0912345678)'
      isValid = false
    } else errors.phone = ''

    setError(errors)
    return isValid
  }

  return (
    <div className='container-fluid min-vh-100 d-flex align-items-center justify-content-center register-container'>
      <div className='card shadow-lg border-0 register-card'>
        <div className='card-body p-5'>
          <div className='text-center mb-4'>
            <div className='bg-primary text-white rounded-circle d-inline-flex align-items-center justify-content-center mb-3 register-logo shadow-sm'>
              <i className='bi bi-shield-plus fs-1'></i>
            </div>
            <h3 className='fw-bold text-dark'>Tạo Tài Khoản</h3>
          </div>

          <form>
            <div className='row g-3 mb-3'>
              {/* Họ và tên */}
              <div className='col-md-6'>
                <label className='form-label small fw-bold text-secondary'>
                  Họ và tên
                </label>
                <div className='input-group'>
                  <span className='input-group-text bg-white border-end-0 text-muted'>
                    <i className='bi bi-person-badge'></i>
                  </span>
                  <input
                    type='text'
                    className={`form-control border-start-0 ps-0 ${error.accountName ? 'is-invalid' : ''}`}
                    name='accountName'
                    value={account.accountName}
                    onChange={handleChange}
                    placeholder='Nhập họ và tên...'
                  />
                  {error.accountName && (
                    <div className='invalid-feedback'>{error.accountName}</div>
                  )}
                </div>
              </div>

              {/* Tên đăng nhập */}
              <div className='col-md-6'>
                <label className='form-label small fw-bold text-secondary'>
                  Tên đăng nhập
                </label>
                <div className='input-group'>
                  <span className='input-group-text bg-white border-end-0 text-muted'>
                    <i className='bi bi-person'></i>
                  </span>
                  <input
                    type='text'
                    className={`form-control border-start-0 ps-0 ${error.contactName ? 'is-invalid' : ''}`}
                    name='contactName'
                    value={account.contactName}
                    onChange={handleChange}
                    placeholder='Nhập tên đăng nhập...'
                  />
                  {error.contactName && (
                    <div className='invalid-feedback'>{error.contactName}</div>
                  )}
                </div>
              </div>
            </div>

            {/* Phone */}
            <div className='mb-3'>
              <label className='form-label small fw-bold text-secondary'>
                Phone liên hệ
              </label>
              <div className='input-group'>
                <span className='input-group-text bg-white border-end-0 text-muted'>
                  <i className='bi bi-phone'></i>
                </span>
                <input
                  type='text'
                  className={`form-control border-start-0 ps-0 ${error.phone ? 'is-invalid' : ''}`}
                  name='phone'
                  value={account.phone}
                  onChange={handleChange}
                  placeholder='Nhập số điện thoại...'
                />
                {error.phone && (
                  <div className='invalid-feedback'>{error.phone}</div>
                )}
              </div>
            </div>

            {/* Email */}
            <div className='mb-3'>
              <label className='form-label small fw-bold text-secondary'>
                Email liên hệ
              </label>
              <div className='input-group'>
                <span className='input-group-text bg-white border-end-0 text-muted'>
                  <i className='bi bi-envelope'></i>
                </span>
                <input
                  type='email'
                  className={`form-control border-start-0 ps-0 ${error.email ? 'is-invalid' : ''}`}
                  name='email'
                  value={account.email}
                  onChange={handleChange}
                  placeholder='Nhập email...'
                />
                {error.email && (
                  <div className='invalid-feedback'>{error.email}</div>
                )}
              </div>
            </div>

            <div className='row g-3 mb-4'>
              {/* Mật khẩu */}
              <div className='col-md-6'>
                <label className='form-label small fw-bold text-secondary'>
                  Mật khẩu
                </label>
                <div className='input-group'>
                  <span className='input-group-text bg-white border-end-0 text-muted'>
                    <i className='bi bi-lock'></i>
                  </span>
                  <input
                    type='password'
                    className={`form-control border-start-0 ps-0 ${error.password ? 'is-invalid' : ''}`}
                    name='password'
                    value={account.password}
                    onChange={handleChange}
                    placeholder='Nhập mật khẩu...'
                  />
                  {error.password && (
                    <div className='invalid-feedback'>{error.password}</div>
                  )}
                </div>
              </div>

              {/* Xác nhận mật khẩu */}
              <div className='col-md-6'>
                <label className='form-label small fw-bold text-secondary'>
                  Xác nhận mật khẩu
                </label>
                <div className='input-group'>
                  <span className='input-group-text bg-white border-end-0 text-muted'>
                    <i className='bi bi-check-circle'></i>
                  </span>
                  <input
                    type='password'
                    className={`form-control border-start-0 ps-0 ${error.confirmPassword ? 'is-invalid' : ''}`}
                    name='confirmPassword'
                    value={account.confirmPassword}
                    onChange={handleChange}
                    placeholder='Nhập lại mật khẩu...'
                  />
                  {error.confirmPassword && (
                    <div className='invalid-feedback'>
                      {error.confirmPassword}
                    </div>
                  )}
                </div>
              </div>
            </div>

            <button
              type='button'
              onClick={createAccount}
              className='btn btn-primary w-100 py-3 shadow-sm register-btn text-white fw-bolder fs-5 text-uppercase'
              style={{ textShadow: '0px 1px 2px rgba(0,0,0,0.4)' }}
            >
              Đăng ký ngay
            </button>
          </form>

          <div className='text-center mt-4 pt-3 border-top'>
            <p className='small text-muted mb-0'>
              Đã có tài khoản?{' '}
              <Link to='/login' className='fw-bold text-decoration-none'>
                Đăng nhập tại đây
              </Link>
            </p>
          </div>
        </div>
      </div>
    </div>
  )
}

export default Register
