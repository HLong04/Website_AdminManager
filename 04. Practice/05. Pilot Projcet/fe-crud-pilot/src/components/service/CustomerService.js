import api from './api'

const REST_API_URL_CUSTOMER = '/accounts'

export const updateCustomer = (customerId, customer) =>
  api.put(`${REST_API_URL_CUSTOMER}/${customerId}`, customer)

export const changePassword = (customerId, customer) =>
  api.patch(`${REST_API_URL_CUSTOMER}/chang-password/${customerId}`, customer)
