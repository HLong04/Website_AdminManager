import React from 'react'
import { useNavigate } from 'react-router-dom'
import { deleteCustomer } from '../../services/CustomerService'

const ListCustomer = ({ list, refreshList }) => {
  const navigator = useNavigate()

  const editCustomer = (id) => {
    navigator(`/edit/${id}`)
  }

  const viewCustomerDetails = (id) => {
    navigator(`/detail/${id}`)
  }

  const removeCustomer = (id) => {
    if (
      window.confirm(`Are you sure you want to delete this customer? ID: ${id}`)
    ) {
      deleteCustomer(id)
        .then(() => {
          refreshList()
        })
        .catch((error) => {
          console.error(error)
        })
    }
  }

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
                  <button
                    className='btn btn-sm btn-outline-danger'
                    onClick={() => removeCustomer(item.id)}
                  >
                    Delete
                  </button>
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
      <div className=''>
        <nav aria-label='Page navigation example'>
          <ul class='pagination justify-content-end'>
            <li class='page-item'>
              <a class='page-link' href='#' aria-label='Previous'>
                <span aria-hidden='true'>&laquo;</span>
                <span class='sr-only'></span>
              </a>
            </li>
            <li class='page-item'>
              <a class='page-link' href='#'>
                1
              </a>
            </li>
            <li class='page-item'>
              <a class='page-link' href='#'>
                2
              </a>
            </li>
            <li class='page-item'>
              <a class='page-link' href='#'>
                3
              </a>
            </li>
            <li class='page-item'>
              <a class='page-link' href='#' aria-label='Next'>
                <span aria-hidden='true'>&raquo;</span>
                <span class='sr-only'></span>
              </a>
            </li>
          </ul>
        </nav>
      </div>
    </>
  )
}

export default ListCustomer
