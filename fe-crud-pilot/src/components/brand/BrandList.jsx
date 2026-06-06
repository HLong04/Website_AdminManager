import { useNavigate } from 'react-router-dom'
import Pagination from '../common/Pagination'
import { deleteBrand } from '../service/BrandService'
import { useState } from 'react'
import { checkProductByBrandId } from '../service/ProductService'
import DeleteConfirm from '../common/DeleteConFirm'
import { toast } from 'react-toastify'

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
  const [brand, setBrand] = useState(null)
  const [showModal, setShowModal] = useState(false)
  const [hasProduct, setHasProduct] = useState(false)

  const AddNewBrand = () => {
    navigator('/admin/brands/create')
  }
  const EditBrand = (id) => {
    navigator(`/admin/brands/edit/${id}`)
  }

  const handleDeleteClick = (selectedBrand) => {
    setBrand(selectedBrand)
    checkProductByBrandId(selectedBrand.brandId)
      .then((response) => {
        setHasProduct(response.data)
        setShowModal(true)
      })
      .catch((error) => {
        console.log(error)
        toast.error('Lỗi khi kiểm tra dữ liệu thương hiệu!')
      })
  }

  const handleConfirmDelete = () => {
    deleteBrand(brand.brandId)
      .then(() => {
        setShowModal(false)
        window.location.reload()
        navigator('/admin/brands', {
          state: {
            message: 'Xóa thương hiệu thành công!',
            type: 'success',
          },
        })
      })
      .catch((error) => console.log(error))
  }

  return (
    <>
      {showModal && (
        <DeleteConfirm
          title='Xác nhận xoá thương hiệu'
          onConfirm={handleConfirmDelete}
          onClose={() => setShowModal(false)}
        >
          {hasProduct ? (
            <>
              Bạn có chắc chắn muốn xoá thương hiệu, nếu khi xoá thì bạn có thể
              xoá các sản phẩm liên quan <strong>{brand.brandName}</strong>?
              Hành động này không thể hoàn tác.
            </>
          ) : (
            <>
              Bạn có muốn xoá thương hiệu <strong>{brand.brandName}</strong>{' '}
              không? Hành động này không thể hoàn tác.
            </>
          )}
        </DeleteConfirm>
      )}
      <div className='card shadow-sm border-0 mb-4'>
        <div className='card-header bg-white py-1 d-flex justify-content-between align-items-center'>
          <div className='mb-0'>
            Tổng <strong>{totalElements}</strong> thương hiệu
          </div>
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
                  <th style={{ width: '300px' }}>Thương hiệu</th>
                  <th className='d-none d-md-table-cell'>Mô tả chi tiết</th>
                  <th
                    className='text-center d-none d-md-table-cell'
                    style={{ width: '150px' }}
                  >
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
                          <img
                            src={`http://localhost:8080/uploads/brands/${brand.logo}`}
                            alt={brand.brandName}
                            className='rounded border d-none d-md-table-cell'
                            width='45'
                            height='45'
                            style={{ objectFit: 'contain' }}
                          />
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
                      <td className='text-center d-none d-md-table-cell'>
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
                              onClick={() => handleDeleteClick(brand)}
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
                    <td colSpan='5' className='text-center text-muted py-4'>
                      <i className='bi bi-inbox fs-3 d-block mb-2'></i>
                      Không có thương hiệu nào
                    </td>
                  </tr>
                )}
              </tbody>
            </table>
          </div>
        </div>
        <Pagination
          currentPage={currentPage}
          totalPages={totalPages}
          onPageChange={onPageChange}
        />
      </div>
    </>
  )
}

export default BrandList
