const Pagination = ({ currentPage, totalPages, onPageChange }) => {
  return (
    <>
      <div className='card-footer bg-white py-3'>
        <div className='d-flex justify-content-between align-items-center'>
          <div className='small text-muted' />
          <nav aria-label='Page navigation'>
            <ul className='pagination pagination-sm mb-0'>
              <li
                className={`page-item ${currentPage === 0 ? 'disabled' : ''}`}
              >
                <a
                  className='page-link'
                  href='#'
                  onClick={() => onPageChange(currentPage - 1)}
                >
                  <i className='bi bi-chevron-left'></i>
                </a>
              </li>

              {[...Array(totalPages)].map((_, index) => (
                <li
                  key={index}
                  className={`page-item ${currentPage === index ? 'active' : ''}`}
                >
                  <a
                    className='page-link'
                    href='#'
                    onClick={() => onPageChange(index)}
                  >
                    {index + 1}
                  </a>
                </li>
              ))}

              <li
                className={`page-item ${currentPage === totalPages - 1 ? 'disabled' : ''}`}
              >
                <a
                  className='page-link'
                  href='#'
                  onClick={() => onPageChange(currentPage + 1)}
                >
                  <i className='bi bi-chevron-right'></i>
                </a>
              </li>
            </ul>
          </nav>
        </div>
      </div>
    </>
  )
}

export default Pagination
