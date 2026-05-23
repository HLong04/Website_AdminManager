import api from './api'

const REST_API_URL_AUTH = '/auth'

export const loginAuth = async (username, password) => {
  const res = await api.post(`${REST_API_URL_AUTH}/log-in`, {
    username,
    password,
  })
  localStorage.setItem('token', res.token)
  return res
}

export const profileAuth = async () => {
  const res = await api.get(`${REST_API_URL_AUTH}/my-info`)
  return res.data
}

export const updateCustomer = (customerId, customer) =>
  api.put(`${REST_API_URL_AUTH}/${customerId}`, customer)

export const changePassword = (customerId, customer) =>
  api.patch(`${REST_API_URL_AUTH}/chang-password/${customerId}`, customer)

export const logoutAuth = async (token) => {
  const res = await api.post(`${REST_API_URL_AUTH}/log-out`, { token })
  localStorage.removeItem('token')
  return res.data
}

export const refreshTokenAuth = async (token) =>
  await api.post(`${REST_API_URL_AUTH}/refresh`, { token })
