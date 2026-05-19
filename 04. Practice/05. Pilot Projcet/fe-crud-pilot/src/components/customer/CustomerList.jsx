import { useNavigate } from 'react-router-dom'

const CustomerList = ({
  customers,
  currentPage,
  totalPages,
  totalElements,
  onPageChange,
}) => {
  const navigator = useNavigate()
  const role = localStorage.getItem('role')
  const token = localStorage.getItem('token')

  const EditCustomer = (id) => {
    navigator(`/admin/customers/edit/${id}`)
  }
  const DeleteCustomer = (id) => {
    navigator(`/admin/customers/delete/${id}`)
  }
  const ChangePassword = (id) => {
    navigator(`/admin/customers/change-password/${id}`)
  }

  return (
    <div>
      <div className='card shadow-sm border-0'>
        <div className='card-header bg-white py-3 d-flex justify-content-between align-items-center'>
          <h5 className='mb-0 fw-bold text-dark'>Danh sách tài khoản</h5>
          {token && role === 'ADMIN' && (
            <button
              className='btn btn-success btn-sm shadow-sm'
              onClick={() => navigator('/admin/customers/create')}
            >
              <i className='bi bi-person-plus me-1'></i> Cấp tài khoản mới
            </button>
          )}
        </div>

        <div className='card-body p-0'>
          <div className='table-responsive'>
            <table className='table table-hover align-middle mb-0'>
              <thead className='table-light'>
                <tr>
                  <th
                    className='ps-4 d-none d-md-table-cell'
                    style={{ width: '80px' }}
                  >
                    ID
                  </th>
                  <th>Người dùng</th>
                  <th className='d-none d-md-table-cell'>Tên đăng nhập</th>
                  <th className='d-none d-md-table-cell'>Thông tin liên hệ</th>
                  <th className='text-center d-none d-md-table-cell'>
                    Vai trò
                  </th>
                  {token && role === 'ADMIN' && (
                    <th className='text-center pe-4' style={{ width: '120px' }}>
                      Thao tác
                    </th>
                  )}
                </tr>
              </thead>
              <tbody>
                {customers && customers.length > 0 ? (
                  customers.map((customer) => (
                    <tr key={customer.accountId}>
                      <td className='ps-4 text-muted d-none d-md-table-cell'>
                        {customer.accountId}
                      </td>
                      <td>
                        <div className='d-flex align-items-center gap-3'>
                          <div>
                            <div className='fw-bold text-dark'>
                              {customer.accountName}
                            </div>
                            <div className='small text-muted'>
                              {customer.email}
                            </div>
                          </div>
                        </div>
                      </td>
                      <td className='font-monospace text-secondary d-none d-md-table-cell'>
                        {customer.contactName}
                      </td>
                      <td className='d-none d-md-table-cell'>
                        <div className='small text-dark'>
                          <i className='bi bi-telephone me-1 text-muted'></i>
                          {customer.phone}
                        </div>
                        <div
                          className='small text-muted text-truncate'
                          style={{ maxWidth: '200px' }}
                        >
                          <i className='bi bi-geo-alt me-1'></i>
                          {customer.address}
                        </div>
                      </td>
                      <td className='text-center d-none d-md-table-cell'>
                        <span
                          className={`badge rounded-pill px-3 ${
                            customer.role === 'ADMIN'
                              ? 'bg-danger-subtle text-danger border border-danger-subtle'
                              : 'bg-success-subtle text-success border border-success-subtle'
                          }`}
                        >
                          {customer.role}
                        </span>
                      </td>
                      {token && role === 'ADMIN' && (
                        <td className='text-center pe-4'>
                          <div className='btn-group shadow-sm'>
                            <button
                              className='btn btn-white btn-sm border'
                              onClick={() => ChangePassword(customer.accountId)}
                              title='Cấp lại mật khẩu'
                            >
                              <i className='bi bi-key text-warning'></i>
                            </button>
                            <button
                              className='btn btn-white btn-sm border'
                              onClick={() => EditCustomer(customer.accountId)}
                              title='Sửa'
                            >
                              <i className='bi bi-pencil text-primary'></i>
                            </button>
                            <button
                              className='btn btn-white btn-sm border'
                              onClick={() => DeleteCustomer(customer.accountId)}
                              title='Khóa/Xóa'
                            >
                              <i className='bi bi-trash text-danger'></i>
                            </button>
                          </div>
                        </td>
                      )}
                    </tr>
                  ))
                ) : (
                  <tr>
                    <td colSpan='4' className='text-center text-muted py-4'>
                      <i className='bi bi-inbox fs-3 d-block mb-2'></i>
                      Không có khách hàng nào
                    </td>
                  </tr>
                )}
              </tbody>
            </table>
          </div>
        </div>

        <div className='card-footer bg-white py-3'>
          <div className='d-flex justify-content-between align-items-center'>
            <div className='small text-muted'>
              Tổng <strong>{totalElements}</strong> khách hàng
            </div>

            <nav aria-label='Page navigation'>
              <ul className='pagination pagination-sm mb-0'>
                <li
                  className={`page-item ${currentPage === 0 ? 'disabled' : ''}`}
                >
                  <a
                    className='page-link'
                    href='#'
                    onClick={() => onPageChange(currentPage - 1)}
                  >
                    <i className='bi bi-chevron-left'></i>
                  </a>
                </li>

                {[...Array(totalPages)].map((_, index) => (
                  <li
                    key={index}
                    className={`page-item ${currentPage === index ? 'active' : ''}`}
                  >
                    <a
                      className='page-link'
                      href='#'
                      onClick={() => onPageChange(index)}
                    >
                      {index + 1}
                    </a>
                  </li>
                ))}

                <li
                  className={`page-item ${currentPage === totalPages - 1 ? 'disabled' : ''}`}
                >
                  <a
                    className='page-link'
                    href='#'
                    onClick={() => onPageChange(currentPage + 1)}
                  >
                    <i className='bi bi-chevron-right'></i>
                  </a>
                </li>
              </ul>
            </nav>
          </div>
        </div>
      </div>
    </div>
  )
}

export default CustomerList
