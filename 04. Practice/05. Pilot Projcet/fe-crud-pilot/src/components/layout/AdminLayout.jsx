import { useEffect, useState } from 'react'
import Footer from './Footer'
import SideBar from './SideBar'
import { useNavigate } from 'react-router-dom'
import { logoutAuth, profileAuth } from '../service/AuthService'
import './AdminLayout.css'

const AdminLayout = ({ children }) => {
  const token = localStorage.getItem('token')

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
          style={{ zIndex: 1030 }} // Đảm bảo backdrop nằm đúng lớp
        />
      )}

      <div id='page-content-wrapper' className='flex-grow-1'>
        <nav className='top-header d-flex justify-content-between align-items-center p-3 border-bottom'>
          {/* CỘT TRÁI: Nút Toggle Sidebar (Chỉ hiện trên Mobile) */}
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

          <div className='d-flex align-items-center text-end'>
            {token ? (
              isMobile ? (
                <div className='position-relative ms-2'>
                  <div
                    className='user-profile cursor-pointer'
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
                        className='position-fixed top-0 start-0 w-100 h-100'
                        onClick={() => setShowMenu(false)}
                        style={{ zIndex: 1040 }}
                      />
                      <div
                        className='position-absolute end-0 mt-2 bg-white rounded-3 shadow border user-dropdown-menu'
                        style={{ zIndex: 1050, minWidth: '200px' }}
                      >
                        <div className='px-3 py-2 border-bottom text-start'>
                          <p className='fw-bold mb-0 small'>
                            {account?.accountName}
                          </p>
                          <p className='text-muted mb-0 user-email-text small'>
                            {account?.email}
                          </p>
                        </div>
                        <ul className='list-unstyled mb-0 py-1'>
                          <li>
                            <button
                              className='btn btn-link text-danger text-decoration-none w-100 text-start px-3 py-2 d-flex align-items-center gap-2'
                              onClick={() => handleLogout()}
                            >
                              <i className='bi bi-box-arrow-right'></i> Đăng
                              xuất
                            </button>
                          </li>
                        </ul>
                      </div>
                    </>
                  )}
                </div>
              ) : (
                <div>
                  <p className='fw-bold mb-0 fs-5 small'>
                    {account?.accountName}
                  </p>
                  <p className='text-muted mb-0 fs-6 user-email-text'>
                    {account?.email}
                  </p>
                </div>
              )
            ) : (
              <button
                className='btn btn-primary px-3 py-2'
                onClick={() => navigator('/login')}
              >
                Đăng nhập
              </button>
            )}
          </div>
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
