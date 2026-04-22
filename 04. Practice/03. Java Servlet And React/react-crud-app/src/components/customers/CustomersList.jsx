import React from 'react'
import { useNavigate } from 'react-router-dom'
import ButtonDelete from './ButtonDelete'

const CustomerList = ({
  list,
  refreshList,
  currentPage,
  totalPages,
  onPageChange,
  notify,
}) => {
  const navigator = useNavigate()

  const editCustomer = (id) => navigator(`/edit/${id}`)
  const viewCustomerDetails = (id) => navigator(`/detail/${id}`)

  return (
    <>
      <table className='table table-striped table-hover table-bordered'>
        <thead className='table-dark'>
          <tr>
            <th>ID</th>
            <th>Full Name</th>
            <th>Birth Date</th>
            <th>Email</th>
            <th>Phone Number</th>
            <th>Address</th>
            <th>Description</th>
            <th>Actions</th>
          </tr>
        </thead>
        <tbody>
          {list && list.length > 0 ? (
            list.map((item) => (
              <tr key={item.id}>
                <td>{item.id}</td>
                <td>
                  {item.firstName} {item.lastName}
                </td>
                <td>{item.birthDate}</td>
                <td>{item.email}</td>
                <td>{item.phone}</td>
                <td>{item.address}</td>
                <td>{item.description}</td>
                <td className='d-flex gap-2'>
                  <button
                    className='btn btn-sm btn-outline-primary'
                    onClick={() => editCustomer(item.id)}
                  >
                    Edit
                  </button>
                  <ButtonDelete
                    id={item.id}
                    refreshList={refreshList}
                    notify={notify}
                  />
                  <button
                    className='btn btn-sm btn-outline-info'
                    onClick={() => viewCustomerDetails(item.id)}
                  >
                    Details
                  </button>
                </td>
              </tr>
            ))
          ) : (
            <tr>
              <td colSpan='8' className='text-center text-muted py-4'>
                Không tìm thấy khách hàng nào...
              </td>
            </tr>
          )}
        </tbody>
      </table>

      {totalPages > 1 && (
        <div className='mt-3'>
          <nav aria-label='Page navigation example'>
            <ul className='pagination justify-content-end'>
              <li
                className={`page-item ${currentPage === 1 ? 'disabled' : ''}`}
              >
                <button
                  className='page-link'
                  onClick={() => onPageChange(currentPage - 1)}
                >
                  <span aria-hidden='true'>&laquo;</span>
                </button>
              </li>

              {[...Array(totalPages)].map((_, index) => {
                const pageNumber = index + 1
                return (
                  <li
                    key={pageNumber}
                    className={`page-item ${currentPage === pageNumber ? 'active' : ''}`}
                  >
                    <button
                      className='page-link'
                      onClick={() => onPageChange(pageNumber)}
                    >
                      {pageNumber}
                    </button>
                  </li>
                )
              })}

              <li
                className={`page-item ${currentPage === totalPages ? 'disabled' : ''}`}
              >
                <button
                  className='page-link'
                  onClick={() => onPageChange(currentPage + 1)}
                >
                  <span aria-hidden='true'>&raquo;</span>
                </button>
              </li>
            </ul>
          </nav>
        </div>
      )}
    </>
  )
}

export default CustomerList
