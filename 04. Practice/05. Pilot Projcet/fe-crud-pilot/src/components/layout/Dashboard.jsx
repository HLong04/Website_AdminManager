import AdminLayout from './AdminLayout'

const Dashboard = () => {
  return (
    <AdminLayout>
      <div className='d-flex justify-content-between align-items-center mb-4'>
        <h2 className='mb-0 fw-bold' id='page-title'>
          Dashboard Overview
        </h2>
      </div>
      <div className='card-body p-5 text-center text-muted'>
        Nội dung trang sẽ hiển thị tại đây.
      </div>
    </AdminLayout>
  )
}

export default Dashboard
