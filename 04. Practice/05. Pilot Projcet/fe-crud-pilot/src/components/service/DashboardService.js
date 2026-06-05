import api from './api'

const REST_API_URL_DASHBOARD = '/dashboard'

export const totalDashboardAdmin = () =>
  api.get(`${REST_API_URL_DASHBOARD}/summary-admin`)

export const totalDashboard = () => api.get(`${REST_API_URL_DASHBOARD}/summary`)
