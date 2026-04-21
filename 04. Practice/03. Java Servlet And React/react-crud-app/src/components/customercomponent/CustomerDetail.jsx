import React, { useEffect, useState } from 'react'
import { useNavigate, useParams } from 'react-router-dom'
import { getCustomerById } from '../../services/CustomerService'

export default function CustomerDetail() {
  const { id } = useParams()
  const navigator = useNavigate()
  const [customer, setCustomer] = useState(null)

  useEffect(() => {
    getCustomerById(id)
      .then((response) => {
        const data = response.data
        // chuyển đổi birthDate về định dạng yyyy-MM-dd để hiển thị đúng trên form
        if (data.birthDate) {
          const date = new Date(data.birthDate)
          const yyyy = date.getFullYear()
          const mm = String(date.getMonth() + 1).padStart(2, '0')
          const dd = String(date.getDate()).padStart(2, '0')
          data.birthDate = `${yyyy}-${mm}-${dd}`
        }
        setCustomer(data)
      })
      .catch((error) => {
        console.error(error)
      })
  }, [id])

  if (!customer) return <div className='text-center mt-5'>Loading...</div>

  return (
    <div className='container py-4'>
      <div className='card shadow-2-strong' style={{ borderRadius: '15px' }}>
        <div className='card-body p-4 p-md-5'>
          <div className='d-flex justify-content-between align-items-center mb-4'>
            <h3>Customer Details</h3>
            <button className='btn-close' onClick={() => navigator('/')} />
          </div>
          <table className='table table-bordered'>
            <tbody>
              <tr>
                <th>ID</th>
                <td>{customer.id}</td>
              </tr>
              <tr>
                <th>First Name</th>
                <td>{customer.firstName}</td>
              </tr>
              <tr>
                <th>Last Name</th>
                <td>{customer.lastName}</td>
              </tr>
              <tr>
                <th>Birth Date</th>
                <td>{customer.birthDate}</td>
              </tr>
              <tr>
                <th>Email</th>
                <td>{customer.email}</td>
              </tr>
              <tr>
                <th>Phone</th>
                <td>{customer.phone}</td>
              </tr>
              <tr>
                <th>Address</th>
                <td>{customer.address}</td>
              </tr>
              <tr>
                <th>Description</th>
                <td>{customer.description}</td>
              </tr>
            </tbody>
          </table>
          <button className='btn btn-secondary' onClick={() => navigator('/')}>
            Back
          </button>
        </div>
      </div>
    </div>
  )
}
