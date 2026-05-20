import { useNavigate } from 'react-router-dom'

const ProductList = ({
  products,
  currentPage,
  totalPages,
  totalElements,
  onPageChange,
}) => {
  const navigator = useNavigate()
  const role = localStorage.getItem('role')
  const token = localStorage.getItem('token')

  const AddNewProduct = () => {
    navigator('/admin/products/create')
  }
  const EditProduct = (productId) => {
    navigator(`/admin/products/edit/${productId}`)
  }
  const DeleteProduct = (productId) => {
    navigator(`/admin/products/delete/${productId}`)
  }
  return (
    <>
      <div className='card shadow-sm border-0'>
        <div className='card-header bg-white py-3 d-flex justify-content-between align-items-center'>
          <h5 className='mb-0 fw-bold text-dark'>Danh sách sản phẩm</h5>
          {token && role === 'ADMIN' && (
            <button
              className='btn btn-success btn-sm shadow-sm'
              onClick={AddNewProduct}
            >
              <i className='bi bi-plus-lg me-1'></i> Thêm mới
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
                  <th>Sản phẩm</th>
                  {/* Cố định chiều rộng các cột phụ để không ép cột thao tác văng ra ngoài */}
                  <th
                    className='d-none d-md-table-cell'
                    style={{ width: '130px' }}
                  >
                    Thương hiệu
                  </th>
                  <th
                    className='text-end'
                    style={{ width: '120px', whiteSpace: 'nowrap' }}
                  >
                    Giá bán
                  </th>
                  <th
                    className='text-center d-none d-md-table-cell'
                    style={{ width: '100px' }}
                  >
                    Số lượng
                  </th>
                  <th
                    className='text-center d-none d-md-table-cell'
                    style={{ width: '140px' }}
                  >
                    Trạng thái
                  </th>
                  {token && role === 'ADMIN' && (
                    <th className='text-center pe-4' style={{ width: '110px' }}>
                      Thao tác
                    </th>
                  )}
                </tr>
              </thead>
              <tbody>
                {products && products.length > 0 ? (
                  products.map((product) => (
                    <tr key={product.productId}>
                      <td className='ps-4 text-muted d-none d-md-table-cell'>
                        {product.productId}
                      </td>
                      <td>
                        <div className='d-flex align-items-center gap-3 text'>
                          <img
                            src={`http://localhost:8080/uploads/products/${product.photo}`}
                            className='rounded border d-none d-md-table-cell'
                            width='45'
                            height='45'
                            alt='product'
                          />
                          <div>
                            <div className='fw-bold text-dark'>
                              {product.productName}
                            </div>
                            <div
                              className='small text-muted text-truncate d-none d-md-table-cell'
                              style={{ maxWidth: '200px' }}
                            >
                              {product.description}
                            </div>
                          </div>
                        </div>
                      </td>
                      <td className='d-none d-md-table-cell'>
                        <span className='badge bg-light text-dark border'>
                          {product.brand.brandName}
                        </span>
                      </td>
                      <td
                        className='text-end fw-bold text-danger'
                        style={{ whiteSpace: 'nowrap' }}
                      >
                        {product.price.toLocaleString()}
                      </td>
                      <td className='text-center font-monospace d-none d-md-table-cell'>
                        {product.quantity}
                      </td>
                      <td className='text-center d-none d-md-table-cell'>
                        <span
                          className={`badge rounded-pill ${
                            product.isActive
                              ? 'bg-success-subtle text-success border border-success-subtle'
                              : 'bg-danger-subtle text-danger border border-danger-subtle'
                          }`}
                        >
                          {product.isActive ? 'Hoạt động' : 'Không hoạt động'}
                        </span>
                      </td>
                      {token && role === 'ADMIN' && (
                        <td className='text-center pe-4'>
                          <div className='btn-group shadow-sm'>
                            <button
                              className='btn btn-white btn-sm border'
                              onClick={() => EditProduct(product.productId)}
                              title='Sửa'
                            >
                              <i className='bi bi-pencil text-primary'></i>
                            </button>
                            <button
                              className='btn btn-white btn-sm border'
                              onClick={() => DeleteProduct(product.productId)}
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
                    <td colSpan='7' className='text-center text-muted py-4'>
                      <i className='bi bi-inbox fs-3 d-block mb-2'></i>
                      Không có sản phẩm nào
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
              Tổng <strong>{totalElements}</strong> sản phẩm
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
    </>
  )
}

export default ProductList
