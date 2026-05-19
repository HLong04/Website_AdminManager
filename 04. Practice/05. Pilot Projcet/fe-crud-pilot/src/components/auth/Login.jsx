import { Link, useNavigate } from 'react-router-dom'
import './Login.css'
import { useState } from 'react'
import { loginAuth } from '../service/AuthService'

const Login = () => {
  const navigator = useNavigate()
  const [username, setUserName] = useState('')
  const [password, setPassword] = useState('')

  const [error, setError] = useState({
    username: '',
    password: '',
    general: '',
  })

  const login = () => {
    if (validateForm()) {
      loginAuth(username, password)
        .then((response) => {
          const role = response.data.role
          const token = response.data.token

          if (role === 'ADMIN') {
            localStorage.setItem('token', token)
            localStorage.setItem('role', role)
            localStorage.setItem('accountId', response.data.id)
            navigator('/admin')
          } else {
            setError({
              ...error,
              general: 'Bạn không có quyền đăng nhập vào hệ thống',
            })
          }
        })
        .catch((error) => {
          const message = error.response.data.message
          if (message) {
            setError({ ...error, general: message })
          } else {
            console.log(error)
            setError({ ...error, general: 'Lỗi không xác định' })
          }
        })
    }
  }

  const validateForm = () => {
    let isValid = true
    const errors = { ...error }

    if (username.trim()) {
      errors.username = ''
    } else {
      errors.username = 'Username không được để trống'
      isValid = false
    }
    if (password.trim()) {
      errors.password = ''
    } else {
      errors.password = 'password không được để trống'
      isValid = false
    }

    setError(errors)
    return isValid
  }

  return (
    <div className='container-fluid min-vh-100 d-flex align-items-center justify-content-center bg-light login-container'>
      <div className='card shadow-lg border-0 login-card'>
        <div className='card-body p-5'>
          <div className='text-center mb-4'>
            <div className='bg-primary text-white rounded-circle d-inline-flex align-items-center justify-content-center mb-3 login-logo'>
              <i className='bi bi-shield-lock fs-2'></i>
            </div>
            <h3 className='fw-bold text-dark'>Đăng Nhập</h3>
            <p className='text-muted small'>Chào mừng quay trở lại!</p>
          </div>

          <form>
            <div className='mb-3'>
              {error.general && (
                <div className='alert alert-danger py-2 text-center'>
                  <i className='bi bi-exclamation-circle me-2'></i>
                  {error.general}
                </div>
              )}
              <label
                htmlFor='username'
                className='form-label small fw-bold text-secondary'
              >
                Tên đăng nhập
              </label>
              <div className='input-group'>
                <span className='input-group-text bg-white border-end-0 text-muted'>
                  <i className='bi bi-person'></i>
                </span>
                <input
                  type='text'
                  className={`form-control border-start-0 ps-0 ${error.username ? 'is-invalid' : ''}`}
                  id='username'
                  onChange={(e) => setUserName(e.target.value)}
                  name='username'
                  value={username}
                />
                {error.username && (
                  <div className='invalid-feedback'>{error.username}</div>
                )}
              </div>
            </div>

            {/* Mật khẩu */}
            <div className='mb-3'>
              <label
                htmlFor='password'
                id='password-label'
                className='form-label small fw-bold text-secondary d-flex justify-content-between'
              >
                Mật khẩu
                <a href='#' className='text-decoration-none small fw-normal'>
                  Quên mật khẩu?
                </a>
              </label>
              <div className='input-group'>
                <span className='input-group-text bg-white border-end-0 text-muted'>
                  <i className='bi bi-lock'></i>
                </span>
                <input
                  type='password'
                  className={`form-control border-start-0 ps-0 ${error.password ? 'is-invalid' : ''}`}
                  id='password'
                  onChange={(e) => setPassword(e.target.value)}
                  name='password'
                  value={password}
                />
                {error.password && (
                  <div className='invalid-feedback'>{error.password}</div>
                )}
              </div>
            </div>

            <button
              type='button'
              className='btn btn-primary w-100 py-2 fw-bold shadow-sm login-btn'
              onClick={login}
            >
              VÀO HỆ THỐNG
            </button>
          </form>

          <div className='text-center mt-4 pt-3 border-top'>
            <p className='small text-muted mb-0'>
              Chưa có tài khoản?{' '}
              <Link to='/register' className='fw-bold text-decoration-none'>
                Đăng ký tại đây
              </Link>
            </p>
          </div>
        </div>
      </div>
    </div>
  )
}

export default Login
