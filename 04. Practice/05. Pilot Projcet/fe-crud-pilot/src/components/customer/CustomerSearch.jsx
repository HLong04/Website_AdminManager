import { useEffect, useState } from 'react'
import AdminLayout from '../layout/AdminLayout'
import CustomerList from './CustomerList'
import { listCustomer, searchCustomers } from '../service/CustomerService'

const CustomerSearch = () => {
  const [keyword, setKeyword] = useState('')
  const [customers, setCustomers] = useState([])
  const [currentPage, setCurrentPage] = useState(0)
  const [totalPages, setTotalPages] = useState(0)
  const [totalElements, setTotalElements] = useState(0)

  const handleSearch = () => {
    setCurrentPage(0)
    if (keyword.trim()) {
      searchCustomers(keyword)
        .then((response) => {
          setCustomers(response.data.content)
          setTotalPages(response.data.page.totalPages)
          setTotalElements(response.data.page.totalElements)
        })
        .catch((error) => console.log(error))
    } else {
      listCustomer(0)
        .then((response) => {
          setCustomers(response.data.content)
          setTotalPages(response.data.page.totalPages)
          setTotalElements(response.data.page.totalElements)
        })
        .catch((error) => console.log(error))
    }
  }

  useEffect(() => {
    listCustomer(currentPage)
      .then((response) => {
        setCustomers(response.data.content)
        setTotalPages(response.data.page.totalPages)
        setTotalElements(response.data.page.totalElements)
      })
      .catch((error) => console.log(error))
  }, [currentPage])

  return (
    <AdminLayout>
      <div className='card shadow-sm border-0 mb-4'>
        <div className='card-body p-3'>
          <form className='row g-3 align-items-center'>
            <div className='col-md-10'>
              <div className='input-group'>
                <span className='input-group-text bg-white border-end-0 text-muted'>
                  <i className='bi bi-search'></i>
                </span>
                <input
                  type='text'
                  value={keyword}
                  onChange={(e) => setKeyword(e.target.value)}
                  className='form-control border-start-0'
                  placeholder='Tìm theo tên, email hoặc số điện thoại...'
                />
              </div>
            </div>

            <div className='col-md-2'>
              <button
                type='button'
                className='btn btn-primary w-100'
                onClick={handleSearch}
              >
                Tìm kiếm
              </button>
            </div>
          </form>
        </div>
      </div>
      <CustomerList
        customers={customers}
        currentPage={currentPage}
        totalPages={totalPages}
        totalElements={totalElements}
        onPageChange={(page) => {
          setCurrentPage(page)
        }}
      />
    </AdminLayout>
  )
}

export default CustomerSearch
