import React, { useEffect, useState } from 'react'
import { useNavigate } from 'react-router-dom'
import ListCustomer from './CustomersList'
import { listCustomer, searchCustomers } from '../../services/CustomerService'

const SearchCustomer = () => {
  const [searchItem, setSearchItem] = useState('')
  const [customers, setCustomers] = useState([])
  const navigator = useNavigate()

  const addNewCustomer = () => {
    navigator('/add')
  }

  const fetchAllCustomers = () => {
    listCustomer()
      .then((response) => setCustomers(response.data))
      .catch((error) => console.log(error))
  }

  useEffect(() => {
    fetchAllCustomers()
  }, [])

  const searchInput = (e) => {
    setSearchItem(e.target.value)
  }

  const handleSearchCustomer = () => {
    if (searchItem.trim() === '') {
      fetchAllCustomers()
    } else {
      searchCustomers(searchItem)
        .then((response) => setCustomers(response.data))
        .catch((error) => console.log(error))
    }
  }

  return (
    <div className='container mt-4'>
      <div className='d-flex justify-content-between align-items-center mb-4 p-3 bg-white rounded shadow-sm'>
        <h4 className='mb-0'>List Customers</h4>
        <div className='input-group w-50'>
          <input
            type='search'
            className='form-control'
            placeholder='Search...'
            onChange={searchInput}
            value={searchItem}
          />
          <button
            className='btn btn-primary'
            type='button'
            onClick={handleSearchCustomer}
          >
            <i className='fas fa-search'>Tìm kiếm</i>
          </button>
        </div>

        <button className='btn btn-primary btn-sm' onClick={addNewCustomer}>
          + Add New
        </button>
      </div>

      <ListCustomer list={customers} refreshList={fetchAllCustomers} />
    </div>
  )
}

export default SearchCustomer
