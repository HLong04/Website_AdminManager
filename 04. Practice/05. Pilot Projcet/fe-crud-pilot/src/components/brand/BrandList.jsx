import { useNavigate } from 'react-router-dom'

const BrandList = ({
  brands,
  currentPage,
  totalPages,
  totalElements,
  onPageChange,
}) => {
  const navigator = useNavigate()
  const role = localStorage.getItem('role')
  const token = localStorage.getItem('token')

  const AddNewBrand = () => {
    navigator('/admin/brands/create')
  }
  const EditBrand = (id) => {
    navigator(`/admin/brands/edit/${id}`)
  }
  const DeleteBrand = (id) => {
    navigator(`/admin/brands/delete/${id}`)
  }

  return (
    <>
      <div className='card shadow-sm border-0'>
        <div className='card-header bg-white py-3 d-flex justify-content-between align-items-center'>
          <h5 className='mb-0 fw-bold text-dark'>Danh sách thương hiệu</h5>
          {token && role === 'ADMIN' && (
            <button
              className='btn btn-success btn-sm shadow-sm'
              onClick={AddNewBrand}
            >
              <i className='bi bi-plus-lg me-1'></i> Thêm thương hiệu
            </button>
          )}
        </div>

        <div className='card-body p-0'>
          <div className='table-responsive'>
            <table className='table table-hover align-middle mb-0'>
              <thead className='table-light'>
                <tr>
                  <th
                    className='d-none d-md-table-cell'
                    style={{ width: '300px' }}
                  >
                    Thương hiệu
                  </th>
                  <th>Mô tả chi tiết</th>
                  <th className='text-center' style={{ width: '150px' }}>
                    Trạng thái
                  </th>
                  {token && role === 'ADMIN' && (
                    <th className='text-center pe-4' style={{ width: '120px' }}>
                      Thao tác
                    </th>
                  )}
                </tr>
              </thead>
              <tbody>
                {brands && brands.length > 0 ? (
                  brands.map((brand) => (
                    <tr key={brand.brandId}>
                      <td>
                        <div className='d-flex align-items-center gap-3'>
                          <div className='bg-light rounded border d-flex align-items-center justify-content-center p-1'>
                            <img
                              src={`http://localhost:8080/uploads/brands/${brand.logo}`}
                              alt={brand.brandName}
                              style={{ width: '45px', height: '45px' }}
                            />
                          </div>
                          <div className='fw-bold text-dark'>
                            {brand.brandName}
                          </div>
                        </div>
                      </td>
                      <td
                        className='text-muted text-truncate d-none d-md-table-cell'
                        style={{ maxWidth: '300px' }}
                      >
                        {brand.description}
                      </td>
                      <td className='text-center'>
                        <span
                          className={`badge rounded-pill ${
                            brand.status
                              ? 'bg-success-subtle text-success border border-success-subtle'
                              : 'bg-danger-subtle text-danger border border-danger-subtle'
                          }`}
                        >
                          {brand.status ? 'Hoạt động' : 'Không hoạt động'}
                        </span>
                      </td>
                      {token && role === 'ADMIN' && (
                        <td className='text-center pe-4'>
                          <div className='btn-group shadow-sm'>
                            <button
                              className='btn btn-white btn-sm border'
                              onClick={() => EditBrand(brand.brandId)}
                              title='Sửa'
                            >
                              <i className='bi bi-pencil text-primary'></i>
                            </button>
                            <button
                              className='btn btn-white btn-sm border'
                              onClick={() => DeleteBrand(brand.brandId)}
                              title='Xóa'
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
                      Không có thương hiệu nào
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
              Tổng <strong>{totalElements}</strong> thương hiệu
            </div>

            <nav aria-label='Page navigation'>
              <ul className='pagination pagination-sm mb-0'>
                {/* Nút Previous */}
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
    </>
  )
}

export default BrandList
