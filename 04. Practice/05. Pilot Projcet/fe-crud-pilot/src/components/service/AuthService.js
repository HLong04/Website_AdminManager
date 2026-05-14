import axios from 'axios'

const REST_API_URL_AUTH = 'http://localhost:8080/api/auth'

export const loginAuth = (username, password) =>
  axios.post(`${REST_API_URL_AUTH}/log-in`, { username, password })
