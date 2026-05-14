import axios from 'axios'

const REST_API_URL_CUSTOMER = 'http://localhost:8080/api/accounts'

export const listCustomer = (page = 0, size = 10) =>
  axios.get(`${REST_API_URL_CUSTOMER}?page=${page}&size=${size}`)

// FE — chỉ 1 ô keyword
export const searchCustomers = (keyword, page = 0, size = 10) =>
  axios.get(
    `${REST_API_URL_CUSTOMER}/search?keyword=${keyword}&page=${page}&size=${size}`,
  )

export const getCustomerId = (customerId) =>
  axios.get(`${REST_API_URL_CUSTOMER}/${customerId}`)

export const createCustomer = (customer) =>
  axios.post(REST_API_URL_CUSTOMER, customer)

export const updateCustomer = (customerId, customer) =>
  axios.put(`${REST_API_URL_CUSTOMER}/${customerId}`, customer)

export const deleteCustomer = (customerId) =>
  axios.delete(`${REST_API_URL_CUSTOMER}/${customerId}`)

export const changePassword = (customerId, customer) =>
  axios.patch(`${REST_API_URL_CUSTOMER}/chang-password/${customerId}`, customer)
