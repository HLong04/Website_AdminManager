import { useEffect, useState } from 'react'
import AdminLayout from '../layout/AdminLayout'
import { useNavigate } from 'react-router-dom'
import { getCustomerId, updateCustomer } from '../service/CustomerService'

const AdminProfile = () => {
  const id = localStorage.getItem('accountId')
  const [profile, setProfile] = useState(null)
  const [account, setAccount] = useState({
    accountName: '',
    contactName: '',
    email: '',
    phone: '',
    address: '',
    role: '',
  })
  const [success, setSuccess] = useState('')

  const [error, setError] = useState({
    accountName: '',
    email: '',
    phone: '',
  })
  const navigator = useNavigate()

  useEffect(() => {
    if (id) {
      getCustomerId(id)
        .then((response) => {
          setProfile(response.data)
          setAccount({
            accountName: response.data.accountName || '',
            contactName: response.data.contactName || '',
            email: response.data.email || '',
            phone: response.data.phone || '',
            address: response.data.address || '',
            role: response.data.role || '',
          })
        })
        .catch((error) => console.log(error))
    }
  }, [id])

  const handleChange = (e) => {
    const { name, value } = e.target
    setAccount({ ...account, [name]: value })
  }

  const updateAccount = () => {
    if (validateForm()) {
      updateCustomer(id, account)
        .then(() => setSuccess('Cập nhật hồ sơ thành công!'))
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

    const emailRegex = /^[^\s@]+@[^\s@]+\.[^\s@]+$/
    if (!account.email.trim()) {
      errors.email = 'Email không được để trống'
      isValid = false
    } else if (!emailRegex.test(account.email)) {
      errors.email = 'Email không đúng định dạng'
      isValid = false
    } else errors.email = ''

    const phoneRegex = /^(09|03|07|08|05)[0-9]{8}$/
    if (!account.phone.trim()) {
      errors.phone = 'Số điện thoại không được để trống'
      isValid = false
    } else if (!phoneRegex.test(account.phone)) {
      errors.phone = 'Số điện thoại không đúng định dạng'
      isValid = false
    } else errors.phone = ''

    setError(errors)
    return isValid
  }

  if (!profile) return <AdminLayout>Đang tải...</AdminLayout>
  return (
    <AdminLayout>
      <div className='mb-4'>
        <h3 className='fw-bold text-dark mb-1'>Hồ sơ cá nhân</h3>
        <p className='text-muted'>
          Quản lý thông tin cá nhân và cài đặt tài khoản của bạn.
        </p>
      </div>

      {/* ✅ Thông báo thành công */}
      {success && (
        <div className='alert alert-success border-0 d-flex align-items-center mb-4'>
          <i className='bi bi-check-circle-fill me-2 fs-5'></i>
          {success}
        </div>
      )}

      <div className='row g-4'>
        <div className='col-lg-4'>
          <div className='card shadow-sm border-0 overflow-hidden'>
            <div
              style={{
                height: '120px',
                backgroundImage:
                  'url("https://images.unsplash.com/photo-1550439062-609e1531270e?auto=format&fit=crop&q=80&w=500")',
                backgroundSize: 'cover',
                backgroundPosition: 'center',
              }}
            />
            <div style={{ marginTop: '-50px', marginBottom: '15px' }}>
              <img
                src={`https://ui-avatars.com/api/?name=${profile.accountName}&background=0d6efd&color=fff&size=150`}
                alt='Avatar'
                className='rounded-circle border border-4 border-white shadow-sm'
                style={{ width: '100px', height: '100px', objectFit: 'cover' }}
              />
            </div>
            <div className='card-body text-center position-relative pt-0'>
              <h5 className='fw-bold mb-1'>{profile.accountName}</h5>
              <p className='text-secondary small mb-3'>
                @{profile.contactName}
              </p>

              <span className='badge bg-success-subtle text-success border border-success-subtle px-3 py-2 rounded-pill mb-3'>
                <i
                  className='bi bi-circle-fill small me-1'
                  style={{ fontSize: '8px' }}
                ></i>
                Đang hoạt động
              </span>

              <ul className='list-group list-group-flush text-start small border-top pt-3'>
                <li className='list-group-item px-0 d-flex justify-content-between align-items-center bg-transparent border-0 py-1'>
                  <span className='text-muted'>
                    <i className='bi bi-shield-check me-2'></i>Chức vụ
                  </span>
                  <span className='fw-medium'>{profile.role}</span>
                </li>
              </ul>
            </div>
          </div>
        </div>

        <div className='col-lg-8'>
          <div className='card shadow-sm border-0'>
            <div className='card-header bg-white py-3 border-bottom'>
              <h6 className='fw-bold mb-0 text-primary'>Thông tin chi tiết</h6>
            </div>

            <div className='card-body p-4'>
              <form>
                <div className='row g-3'>
                  {/* Họ và Tên */}
                  <div className='col-md-6'>
                    <label className='form-label fw-medium small text-secondary'>
                      Họ và Tên
                    </label>
                    <input
                      type='text'
                      className={`form-control ${error.accountName ? 'is-invalid' : ''}`}
                      name='accountName'
                      value={account.accountName}
                      onChange={handleChange}
                    />
                    {error.accountName && (
                      <div className='invalid-feedback'>
                        {error.accountName}
                      </div>
                    )}
                  </div>

                  {/* Tên đăng nhập */}
                  <div className='col-md-6'>
                    <label className='form-label fw-medium small text-secondary'>
                      Tên đăng nhập
                    </label>
                    <input
                      type='text'
                      className='form-control bg-light'
                      value={profile.contactName}
                      readOnly
                      title='Không thể thay đổi tên đăng nhập'
                    />
                  </div>

                  {/* Email */}
                  <div className='col-md-6'>
                    <label className='form-label fw-medium small text-secondary'>
                      Email liên hệ
                    </label>
                    <div className='input-group'>
                      <span className='input-group-text bg-light'>
                        <i className='bi bi-envelope'></i>
                      </span>
                      <input
                        type='email'
                        className={`form-control ${error.email ? 'is-invalid' : ''}`}
                        name='email'
                        value={account.email}
                        onChange={handleChange}
                      />
                      {error.email && (
                        <div className='invalid-feedback'>{error.email}</div>
                      )}
                    </div>
                  </div>

                  {/* Số điện thoại */}
                  <div className='col-md-6'>
                    <label className='form-label fw-medium small text-secondary'>
                      Số điện thoại
                    </label>
                    <div className='input-group'>
                      <span className='input-group-text bg-light'>
                        <i className='bi bi-telephone'></i>
                      </span>
                      <input
                        type='tel'
                        className={`form-control ${error.phone ? 'is-invalid' : ''}`}
                        name='phone'
                        value={account.phone}
                        onChange={handleChange}
                      />
                      {error.phone && (
                        <div className='invalid-feedback'>{error.phone}</div>
                      )}
                    </div>
                  </div>

                  {/* Địa chỉ */}
                  <div className='col-12'>
                    <label className='form-label fw-medium small text-secondary'>
                      Địa chỉ / Khu vực
                    </label>
                    <div className='input-group'>
                      <span className='input-group-text bg-light'>
                        <i className='bi bi-geo-alt'></i>
                      </span>
                      <input
                        type='text'
                        className='form-control'
                        name='address'
                        value={account.address}
                        onChange={handleChange}
                      />
                    </div>
                  </div>
                </div>

                <div className='d-flex justify-content-end gap-2 mt-4 pt-3 border-top'>
                  <button
                    type='button'
                    className='btn btn-light border px-4'
                    onClick={() => navigator('/admin')}
                  >
                    Quay lại
                  </button>
                  <button
                    type='button'
                    className='btn btn-primary px-5 shadow-sm'
                    onClick={updateAccount}
                  >
                    <i className='bi bi-person-check me-2'></i>
                    Cập nhật hồ sơ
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

export default AdminProfile
