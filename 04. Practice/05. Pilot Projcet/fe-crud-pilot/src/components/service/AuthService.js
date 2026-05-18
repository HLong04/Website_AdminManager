import axios from 'axios'

const REST_API_URL_AUTH = 'http://localhost:8080/api/auth'

export const loginAuth = (username, password) =>
  axios.post(`${REST_API_URL_AUTH}/log-in`, { username, password })

export const registerAuth = (account) =>
  axios.post(`${REST_API_URL_AUTH}/register`, account)

export const logoutAuth = (token) =>
  axios.post(`${REST_API_URL_AUTH}/log-out`, { token })

export const refreshTokenAuth = (token) =>
  axios.post(`${REST_API_URL_AUTH}/refresh`, { token })
