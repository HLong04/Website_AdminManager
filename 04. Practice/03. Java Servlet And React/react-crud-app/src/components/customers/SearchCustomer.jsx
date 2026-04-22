import React, { useEffect, useState } from 'react'
import { useNavigate, useLocation } from 'react-router-dom'
import CustomerList from './CustomersList'
import {
  listCustomer,
  searchCustomersPage,
} from '../../services/CustomerService'

const SearchCustomer = () => {
  const [searchItem, setSearchItem] = useState('')
  const [customers, setCustomers] = useState([])
  const [currentPage, setCurrentPage] = useState(1)
  const [totalPages, setTotalPages] = useState(0)
  const [searchKeyword, setSearchKeyword] = useState('')
  const [notification, setNotification] = useState(null)

  const navigator = useNavigate()
  const location = useLocation()

  const addNewCustomer = () => navigator('/add')
  const searchInput = (e) => setSearchItem(e.target.value)

  const showNotification = (message, type = 'success') => {
    setNotification({ message, type })
    setTimeout(() => setNotification(null), 3000)
  }

  const listCustomerOrSearch = (pageNumber = 1, keyword = '') => {
    const apiCall = keyword
      ? searchCustomersPage(pageNumber, keyword)
      : listCustomer(pageNumber)

    apiCall
      .then((response) => {
        setCustomers(response.data)
        setTotalPages(response.totalPages)
        setCurrentPage(response.currentPage)
      })
      .catch((error) => {
        console.log(error)
        showNotification('Có lỗi xảy ra!', 'danger')
      })
  }

  const handleSearchCustomer = () => {
    setCurrentPage(1)
    setSearchKeyword(searchItem)
  }

  useEffect(() => {
    if (location.state?.message) {
      const { message, type } = location.state
      navigator(location.pathname, { replace: true, state: {} })
      const timer = setTimeout(() => {
        showNotification(message, type || 'success')
      }, 0)
      return () => clearTimeout(timer)
    }
  }, [location.state])

  useEffect(() => {
    listCustomerOrSearch(currentPage, searchKeyword)
  }, [currentPage, searchKeyword])

  return (
    <div className='container mt-4'>
      {notification && (
        <div
          className={`alert alert-${notification.type} alert-dismissible fade show`}
          role='alert'
        >
          {notification.message}
          <button
            type='button'
            className='btn-close'
            onClick={() => setNotification(null)}
          />
        </div>
      )}

      <div className='d-flex justify-content-between align-items-center mb-4 p-3 bg-white rounded shadow-sm'>
        <h4 className='mb-0'>List Customers</h4>

        <div className='input-group w-50'>
          <input
            type='search'
            className='form-control'
            placeholder='Search name...'
            onChange={searchInput}
            value={searchItem}
          />
          <button
            className='btn btn-primary d-flex align-items-center gap-2'
            type='button'
            onClick={handleSearchCustomer}
          >
            <i className='fas fa-search'></i> <span>Search</span>
          </button>
        </div>

        <button className='btn btn-primary btn-sm' onClick={addNewCustomer}>
          + Add New
        </button>
      </div>

      <CustomerList
        list={customers}
        refreshList={() => listCustomerOrSearch(currentPage, searchKeyword)}
        currentPage={currentPage}
        totalPages={totalPages}
        onPageChange={(newPage) => setCurrentPage(newPage)}
        notify={showNotification}
      />
    </div>
  )
}

export default SearchCustomer
