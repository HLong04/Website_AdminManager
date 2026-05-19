import api from './api'

const REST_API_URL_CUSTOMER = '/accounts'

export const listCustomer = (page = 0, size = 10) =>
  api.get(`${REST_API_URL_CUSTOMER}?page=${page}&size=${size}`)

export const searchCustomers = (keyword, page = 0, size = 10) =>
  api.get(
    `${REST_API_URL_CUSTOMER}/search?keyword=${keyword}&page=${page}&size=${size}`,
  )

export const getCustomerId = (customerId) =>
  api.get(`${REST_API_URL_CUSTOMER}/${customerId}`)

export const createCustomer = (customer) =>
  api.post(REST_API_URL_CUSTOMER, customer)

export const updateCustomer = (customerId, customer) =>
  api.put(`${REST_API_URL_CUSTOMER}/${customerId}`, customer)

export const deleteCustomer = (customerId) =>
  api.delete(`${REST_API_URL_CUSTOMER}/${customerId}`)

export const changePassword = (customerId, customer) =>
  api.patch(`${REST_API_URL_CUSTOMER}/chang-password/${customerId}`, customer)
