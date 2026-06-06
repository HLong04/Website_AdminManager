import { Navigate, Outlet } from 'react-router-dom'

const ProtectedRoute = () => {
  const token = localStorage.getItem('token')
  const role = localStorage.getItem('role')
  const accountId = localStorage.getItem('accountId')

  if (!token || !accountId) return <Navigate to='/login' />

  if (role !== 'ADMIN') return <Navigate to='/unauthorized' />

  return <Outlet />
}

export default ProtectedRoute
