const StatusConfirm = ({
  title,
  brandName,
  currentStatus,
  onConfirm,
  onClose,
}) => {
  return (
    <div
      className='modal d-block'
      style={{ backgroundColor: 'rgba(0,0,0,0.5)' }}
    >
      <div className='modal-dialog modal-dialog-centered'>
        <div className='modal-content'>
          <div className='modal-header'>
            <h5 className='modal-title'>{title}</h5>
            <button
              type='button'
              className='btn-close'
              onClick={onClose}
            ></button>
          </div>

          <div className='modal-body'>
            Bạn có chắc muốn{' '}
            <strong>{currentStatus ? 'kích hoạt' : 'ngừng hoạt động'}</strong>{' '}
            thương hiệu <strong>{brandName}</strong> không?
            <br />
            <br />
            Việc thay đổi trạng thái có thể ảnh hưởng đến các sản phẩm liên quan
            và khả năng hiển thị của thương hiệu trong hệ thống.
          </div>

          <div className='modal-footer'>
            <button
              type='button'
              className='btn btn-secondary'
              onClick={onClose}
            >
              Huỷ
            </button>

            <button
              type='button'
              className={`btn ${currentStatus ? 'btn-success' : 'btn-warning'}`}
              onClick={onConfirm}
            >
              {currentStatus ? 'Kích hoạt' : 'Ngừng hoạt động'}
            </button>
          </div>
        </div>
      </div>
    </div>
  )
}

export default StatusConfirm
