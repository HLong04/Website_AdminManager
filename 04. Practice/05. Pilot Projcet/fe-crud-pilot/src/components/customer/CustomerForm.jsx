import { useEffect, useState } from 'react'
import AdminLayout from '../layout/AdminLayout'
import { useNavigate, useParams } from 'react-router-dom'
import {
  createCustomer,
  getCustomerId,
  updateCustomer,
} from '../service/CustomerService'

const CustomerForm = () => {
  const { id } = useParams()
  const navigator = useNavigate()

  const [customer, setCustomer] = useState({
    accountName: '',
    contactName: '',
    password: '',
    email: '',
    phone: '',
    address: '',
    role: '',
    isActive: true,
  })

  const [success, setSuccess] = useState('')
  const [error, setError] = useState({
    accountName: '',
    contactName: '',
    password: '',
    confirmPassword: '',
    email: '',
    phone: '',
  })

  useEffect(() => {
    if (id) {
      getCustomerId(id)
        .then((response) => {
          setCustomer(response.data)
        })
        .catch((error) => {
          console.log(error)
        })
    }
  }, [id])

  const handleChange = (e) => {
    const { name, value } = e.target
    setCustomer({
      ...customer,
      [name]: value,
    })
  }

  const saveOrUpdateCustomer = (e) => {
    e.preventDefault()

    if (validateForm()) {
      if (id) {
        updateCustomer(id, customer)
          .then(() => {
            setSuccess('Cập nhật Customer thành công')
          })
          .catch((error) => {
            console.log(error.response.data)
          })
      } else {
        createCustomer(customer)
          .then(() =>
            navigator('/admin/customers', {
              state: { message: 'Thêm tài khoản thành công!', type: 'success' },
            }),
          )
          .catch((error) => console.error(error))
      }
    }
  }

  const validateForm = () => {
    let isValid = true
    const errors = { ...error }

    if (!customer.accountName?.trim()) {
      errors.accountName = 'Tên không được để trống'
      isValid = false
    }

    if (!customer.contactName?.trim()) {
      errors.contactName = 'Contact không được để trống'
      isValid = false
    }

    if (!id) {
      if (!customer.password || customer.password.length < 6) {
        errors.password = 'Password phải từ 6 kí tự trở lên!'
        isValid = false
      }
    }

    const emailRegex = /^[^\s@]+@[^\s@]+\.[^\s@]+$/
    if (!customer.email || !emailRegex.test(customer.email)) {
      errors.email = 'Phải nhập đúng định dạng email'
      isValid = false
    }

    if (!customer.phone?.trim()) {
      errors.phone = 'Số điện thoại không được bỏ trống'
      isValid = false
    }

    if (!customer.role?.trim()) {
      errors.role = 'Vui lòng chọn quyền hạn'
      isValid = false
    }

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
      <div className='mb-4'>
        <h3 className='fw-bold mb-0' id='form-title'>
          {id ? 'Cập nhật tài khoản' : 'Tạo mới tài khoản'}
        </h3>
      </div>

      <form id='account-form' onSubmit={saveOrUpdateCustomer}>
        <input type='hidden' id='accountID' name='accountID' value={id || ''} />

        <div className='row g-4'>
          <div className='col-lg-8'>
            <div className='card shadow-sm border-0 mb-4'>
              <div className='card-header bg-white py-3'>
                <h6 className='fw-bold mb-0'>Thông tin đăng nhập</h6>
              </div>

              <div className='card-body p-4'>
                <div className='row g-3'>
                  <div className={id ? 'col-md-12' : 'col-md-6'}>
                    <label
                      htmlFor='accountName'
                      className='form-label fw-medium'
                    >
                      Tên đăng nhập <span className='text-danger'>*</span>
                    </label>
                    <div className='input-group'>
                      <span className='input-group-text bg-light'>
                        <i className='bi bi-person-badge'></i>
                      </span>
                      <input
                        type='text'
                        className={`form-control ${error.accountName ? 'is-invalid' : ''}`}
                        id='accountName'
                        name='accountName'
                        value={customer.accountName}
                        onChange={handleChange}
                        placeholder='VD: admin_longnh'
                        disabled={id}
                      />
                      {error.accountName && (
                        <div className='invalid-feedback'>
                          {error.accountName}
                        </div>
                      )}
                    </div>
                  </div>

                  {!id && (
                    <div className='col-md-6'>
                      <label
                        htmlFor='password'
                        className='form-label fw-medium'
                      >
                        Mật khẩu <span className='text-danger'>*</span>
                      </label>
                      <div className='input-group'>
                        <span className='input-group-text bg-light'>
                          <i className='bi bi-shield-lock'></i>
                        </span>
                        <input
                          type='password'
                          className={`form-control ${error.password ? 'is-invalid' : ''}`}
                          id='password'
                          name='password'
                          value={customer.password}
                          onChange={handleChange}
                          placeholder='Nhập mật khẩu...'
                        />
                        {error.password && (
                          <div className='invalid-feedback'>
                            {error.password}
                          </div>
                        )}
                      </div>
                    </div>
                  )}
                </div>
              </div>
            </div>

            <div className='card shadow-sm border-0 mb-4'>
              <div className='card-header bg-white py-3'>
                <h6 className='fw-bold mb-0'>Hồ sơ liên hệ</h6>
              </div>
              <div className='card-body p-4'>
                <div className='row g-3'>
                  <div className='col-md-12'>
                    <label
                      htmlFor='contactName'
                      className='form-label fw-medium'
                    >
                      Tên người liên hệ (Contact Name)
                      <span className='text-danger'>*</span>
                    </label>
                    <input
                      type='text'
                      className={`form-control ${error.contactName ? 'is-invalid' : ''}`}
                      id='contactName'
                      name='contactName'
                      value={customer.contactName}
                      onChange={handleChange}
                      placeholder='VD: Nguyễn Hoàng Long'
                    />
                    {error.contactName && (
                      <div className='invalid-feedback'>
                        {error.contactName}
                      </div>
                    )}
                  </div>

                  <div className='col-md-6'>
                    <label htmlFor='email' className='form-label fw-medium'>
                      Địa chỉ Email <span className='text-danger'>*</span>
                    </label>
                    <div className='input-group'>
                      <span className='input-group-text bg-light'>
                        <i className='bi bi-envelope'></i>
                      </span>
                      <input
                        type='email'
                        className={`form-control ${error.email ? 'is-invalid' : ''}`}
                        id='email'
                        name='email'
                        value={customer.email}
                        onChange={handleChange}
                        placeholder='email@example.com'
                      />
                      {error.email && (
                        <div className='invalid-feedback'>{error.email}</div>
                      )}
                    </div>
                  </div>

                  <div className='col-md-6'>
                    <label htmlFor='phone' className='form-label fw-medium'>
                      Số điện thoại <span className='text-danger'>*</span>
                    </label>
                    <div className='input-group'>
                      <span className='input-group-text bg-light'>
                        <i className='bi bi-telephone'></i>
                      </span>
                      <input
                        type='tel'
                        className={`form-control ${error.phone ? 'is-invalid' : ''}`}
                        id='phone'
                        name='phone'
                        value={customer.phone}
                        onChange={handleChange}
                        placeholder='0912 345 678'
                      />
                      {error.phone && (
                        <div className='invalid-feedback'>{error.phone}</div>
                      )}
                    </div>
                  </div>

                  <div className='col-md-12 mt-3'>
                    <label htmlFor='address' className='form-label fw-medium'>
                      Địa chỉ cư trú
                    </label>
                    <textarea
                      className='form-control'
                      id='address'
                      name='address'
                      rows='3'
                      value={customer.address}
                      onChange={handleChange}
                      placeholder='Nhập số nhà, đường, phường, quận...'
                    ></textarea>
                  </div>
                </div>
              </div>
            </div>
          </div>

          <div className='col-lg-4'>
            <div className='card shadow-sm border-0 mb-4'>
              <div className='card-body p-4'>
                <h6 className='fw-bold mb-3'>Trạng thái</h6>

                <div className='form-check form-switch fs-5'>
                  <input
                    className='form-check-input'
                    type='checkbox'
                    role='switch'
                    id='isActive'
                    checked={customer.isActive ?? true}
                    onChange={(e) =>
                      setCustomer({ ...customer, isActive: e.target.checked })
                    }
                  />
                  <label
                    className='form-check-label fs-6 mt-1 ms-2'
                    htmlFor='isActive'
                  >
                    {customer.isActive ? 'Đang hoạt động' : 'Đã bị khoá'}
                  </label>
                </div>
              </div>
            </div>

            <div className='card shadow-sm border-0 mb-4'>
              <div className='card-body p-4'>
                <h6 className='fw-bold mb-3'>Phân quyền</h6>
                <label htmlFor='role' className='form-label fw-medium'>
                  Chọn vai trò <span className='text-danger'>*</span>
                </label>
                <select
                  className={`form-select ${error.role ? 'is-invalid' : ''}`}
                  id='role'
                  name='role'
                  value={customer.role}
                  onChange={handleChange}
                >
                  <option value=''>-- Chọn quyền hạn --</option>
                  <option value='ADMIN'>Quản trị viên</option>
                  <option value='USER'>Người dùng</option>
                </select>
                {error.role && (
                  <div className='invalid-feedback'>{error.role}</div>
                )}

                <div className='form-text small mt-2'>
                  Lưu ý: Quản trị viên (ADMIN) có toàn quyền truy cập hệ thống.
                </div>
              </div>
            </div>

            <div className='alert alert-info border-0 shadow-sm rounded-3'>
              <h6 className='alert-heading fw-bold'>
                <i className='bi bi-info-circle me-1'></i> Lưu ý bảo mật
              </h6>
              <p className='mb-0 small'>
                Khi cấp tài khoản mới, yêu cầu người dùng đổi mật khẩu ở lần
                đăng nhập đầu tiên.
              </p>
            </div>
          </div>
        </div>

        <div className='d-flex justify-content-end gap-2 mt-4 pt-3 border-top'>
          <button
            type='button'
            className='btn btn-light border px-4'
            onClick={() => navigator('/admin/customers')}
          >
            Hủy bỏ
          </button>

          <button type='submit' className='btn btn-primary px-5 shadow-sm'>
            <i className='bi bi-person-check me-1'></i>
            {id ? 'Cập nhật tài khoản' : 'Lưu tài khoản'}
          </button>
        </div>
      </form>
    </AdminLayout>
  )
}

export default CustomerForm
