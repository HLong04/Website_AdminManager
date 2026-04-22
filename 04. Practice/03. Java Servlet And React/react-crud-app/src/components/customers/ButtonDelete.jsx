import React, { useRef } from 'react'
import { deleteCustomer } from '../../services/CustomerService'

const ButtonDelete = ({ id, refreshList, notify }) => {
  const dialogRef = useRef(null)

  const openDialog = () => {
    dialogRef.current.showModal()
  }

  const closeDialog = () => {
    dialogRef.current.close()
  }

  const removeCustomer = (e) => {
    e.preventDefault()
    closeDialog()
    deleteCustomer(id)
      .then(() => {
        refreshList()
        notify('Xóa khách hàng thành công!', 'success')
      })
      .catch((error) => {
        console.error(error)
        notify('Xóa khách hàng thất bại!', 'danger')
      })
  }

  return (
    <div>
      <dialog
        ref={dialogRef}
        style={{
          borderRadius: '8px',
          padding: '20px',
          border: 'none',
          boxShadow: '0 4px 12px rgba(0,0,0,0.1)',
        }}
      >
        <form>
          <p>
            <label>Bạn có chắc chắn muốn xóa khách hàng ID: {id} không?</label>
          </p>
          <div className='d-flex justify-content-end gap-2 mt-3'>
            <button
              type='button'
              className='btn btn-secondary'
              onClick={closeDialog}
            >
              Cancel
            </button>
            <button
              type='button'
              className='btn btn-danger'
              onClick={removeCustomer}
            >
              Confirm Delete
            </button>
          </div>
        </form>
      </dialog>

      <button className='btn btn-sm btn-outline-danger' onClick={openDialog}>
        Delete
      </button>
    </div>
  )
}

export default ButtonDelete
