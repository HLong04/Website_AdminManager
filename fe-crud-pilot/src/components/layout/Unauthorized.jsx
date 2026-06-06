import { useNavigate } from 'react-router-dom'

const Unauthorized = () => {
  const navigate = useNavigate()

  return (
    <div
      className='d-flex flex-column justify-content-center align-items-center w-100'
      style={{ minHeight: '75vh', backgroundColor: '#f8f9fa' }}
    >
      <div
        className='text-center p-5 bg-white rounded-4 shadow-sm border'
        style={{ maxWidth: '500px' }}
      >
        <div className='mb-4'>
          <span style={{ fontSize: '80px' }}>🛡️</span>
        </div>

        <h1 className='display-3 fw-bold text-danger mb-2'>403</h1>

        <h3 className='fw-bold text-dark mb-3'>Truy Cập Bị Từ Chối!</h3>

        <p className='text-muted mb-4'>
          Rất tiếc, tài khoản của bạn hiện tại không được cấp quyền để xem dữ
          liệu hoặc thực hiện thao tác trên trang này. Vui lòng liên hệ Quản trị
          viên nếu đây là một sự nhầm lẫn.
        </p>

        <div className='d-flex justify-content-center gap-3'>
          <button
            className='btn btn-outline-secondary px-4 rounded-pill'
            onClick={() => navigate(-1)}
          >
            <i className='fas fa-arrow-left me-2'></i> Quay lại
          </button>
          <button
            className='btn btn-primary px-4 rounded-pill shadow-sm'
            onClick={() => navigate('/admin')}
          >
            Về Trang Chủ <i className='fas fa-home ms-2'></i>
          </button>
        </div>
      </div>
    </div>
  )
}

export default Unauthorized
