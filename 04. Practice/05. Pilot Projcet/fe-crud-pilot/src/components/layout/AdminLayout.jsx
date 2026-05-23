import { useEffect, useState } from 'react'
import Footer from './Footer'
import SideBar from './SideBar'
import { useNavigate } from 'react-router-dom'
import { logoutAuth, profileAuth } from '../service/AuthService'
import './AdminLayout.css'

const AdminLayout = ({ children }) => {
  const accountId = localStorage.getItem('accountId')
  const token = localStorage.getItem('token')
  const role = localStorage.getItem('role')

  const [isMobile, setIsMobile] = useState(window.innerWidth <= 768)
  const [isSidebarOpen, setIsSidebarOpen] = useState(!isMobile)
  const [showMenu, setShowMenu] = useState(false)
  const navigator = useNavigate()
  const [account, setAccount] = useState(null)

  useEffect(() => {
    const handleResize = () => {
      const mobile = window.innerWidth <= 768
      setIsMobile(mobile)
      setIsSidebarOpen(!mobile)
    }
    window.addEventListener('resize', handleResize)
    return () => window.removeEventListener('resize', handleResize)
  }, [])

  useEffect(() => {
    if (token) {
      profileAuth()
        .then((data) => setAccount(data))
        .catch((error) => console.log(error))
    }
  }, [token])

  const handleLogout = () => {
    logoutAuth(token)
      .then(() => {
        localStorage.clear()
        navigator('/')
      })
      .catch((error) => console.log(error))
  }

  return (
    <div className='d-flex position-relative' id='wrapper'>
      <SideBar isOpen={isSidebarOpen} onClose={() => setIsSidebarOpen(false)} />

      {isMobile && isSidebarOpen && (
        <div
          className='position-fixed top-0 start-0 w-100 h-100 bg-dark admin-backdrop'
          onClick={() => setIsSidebarOpen(false)}
        />
      )}

      <div id='page-content-wrapper' className='flex-grow-1'>
        <nav className='top-header d-flex justify-content-between align-items-center p-3 border-bottom'>
          <div className='d-flex align-items-center'>
            {isMobile && (
              <button
                className='icon-btn me-2 btn btn-light'
                id='sidebar-toggle'
                title='Thu gọn/Mở rộng Sidebar'
                onClick={() => setIsSidebarOpen(!isSidebarOpen)}
              >
                <i className='bi bi-list fs-4'></i>
              </button>
            )}
          </div>

          {token ? (
            <div className='position-relative ms-2'>
              <div
                className='user-profile'
                onClick={() => setShowMenu(!showMenu)}
              >
                <img
                  src='https://ui-avatars.com/api/?name=Admin+User&background=0d6efd&color=fff'
                  alt='User Avatar'
                  className='rounded-circle'
                  width='40'
                  height='40'
                />
              </div>

              {showMenu && (
                <>
                  <div
                    className='position-fixed top-0 start-0 w-100 h-100 user-dropdown-backdrop'
                    onClick={() => setShowMenu(false)}
                  />
                  <div className='position-absolute end-0 mt-2 bg-white rounded-3 shadow border user-dropdown-menu'>
                    <div className='px-3 py-2 border-bottom'>
                      <p className='fw-bold mb-0 small'>
                        {account?.accountName}
                      </p>
                      <p className='text-muted mb-0 user-email-text'>
                        {account?.email}
                      </p>
                    </div>
                    {accountId ? (
                      <ul className='list-unstyled mb-0 py-1'>
                        {token && role === 'ADMIN' && (
                          <>
                            <li>
                              <button
                                className='btn btn-link text-dark text-decoration-none w-100 text-start px-3 py-2 d-flex align-items-center gap-2'
                                onClick={() => {
                                  navigator('/admin/profile')
                                  setShowMenu(false)
                                }}
                              >
                                <i className='bi bi-person-circle'></i> Thông
                                tin cá nhân
                              </button>
                            </li>
                            <li>
                              <button
                                className='btn btn-link text-dark text-decoration-none w-100 text-start px-3 py-2 d-flex align-items-center gap-2'
                                onClick={() => {
                                  navigator('/admin/change-password')
                                  setShowMenu(false)
                                }}
                              >
                                <i className='bi bi-key'></i> Đổi mật khẩu
                              </button>
                            </li>
                          </>
                        )}
                        <li className='border-top'>
                          <button
                            className='btn btn-link text-danger text-decoration-none w-100 text-start px-3 py-2 d-flex align-items-center gap-2'
                            onClick={() => handleLogout()}
                          >
                            <i className='bi bi-box-arrow-right'></i> Đăng xuất
                          </button>
                        </li>
                      </ul>
                    ) : (
                      <ul className='list-unstyled mb-0 py-1'>
                        <li className='border-top'>
                          <button
                            className='btn btn-link text-danger text-decoration-none w-100 text-start px-3 py-2 d-flex align-items-center gap-2'
                            onClick={() => {
                              navigator('/login')
                              setShowMenu(false)
                            }}
                          >
                            <i className='bi bi-box-arrow-right'></i> Đăng nhập
                          </button>
                        </li>
                      </ul>
                    )}
                  </div>
                </>
              )}
            </div>
          ) : (
            <button
              className='btn btn-primary px-3 py-2'
              onClick={() => navigator('/login')}
            >
              Đăng nhập
            </button>
          )}
        </nav>

        <div className='container-fluid p-4'>
          <div className='card shadow-sm border-0 rounded-3'>{children}</div>
        </div>

        <Footer />
      </div>
    </div>
  )
}

export default AdminLayout
