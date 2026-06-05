const getDisplayPages = (currentPage, totalPages, n = 2) => {
  const result = []
  if (totalPages === 0) return result

  const page = currentPage + 1

  let startPage = page - n
  let endPage = page + n
<<<<<<< HEAD
  
=======
>>>>>>> 05b3a758ec56bec24ee82d4dca47dfed220166e9
  // trang trước
  if (startPage < 1) {
    endPage += 1 - startPage
    startPage = 1
  }

  if (endPage > totalPages) {
    startPage -= endPage - totalPages
    endPage = totalPages
  }

  if (startPage < 1) startPage = 1
  if (endPage - startPage + 1 > 2 * n + 1) endPage = startPage + 2 * n

  if (startPage > 1) {
    result.push({ page: 1, isCurrent: page === 1, isEllipsis: false })
    if (startPage > 2)
      result.push({ page: 0, isCurrent: false, isEllipsis: true })
  }

  for (let i = startPage; i <= endPage; i++) {
    result.push({ page: i, isCurrent: i === page, isEllipsis: false })
  }

  if (endPage < totalPages) {
    if (endPage < totalPages - 1)
      result.push({ page: 0, isCurrent: false, isEllipsis: true })
    result.push({
      page: totalPages,
      isCurrent: page === totalPages,
      isEllipsis: false,
    })
  }

  return result
}

const Pagination = ({ currentPage, totalPages, onPageChange }) => {
  const pages = getDisplayPages(currentPage, totalPages)

  if (totalPages <= 1) return null

  return (
    <div className='card-footer bg-white py-3'>
      <div className='d-flex justify-content-end'>
        <nav>
          <ul className='pagination pagination-sm mb-0'>
            <li className={`page-item ${currentPage === 0 ? 'disabled' : ''}`}>
              <button
                className='page-link'
                onClick={() => {
                  if (currentPage > 0) onPageChange(currentPage - 1)
                }}
              >
                <i className='bi bi-chevron-left'></i>
              </button>
            </li>

            {pages.map((p, index) =>
              p.isEllipsis ? (
                <li key={`ellipsis-${index}`} className='page-item disabled'>
                  <span className='page-link'>...</span>
                </li>
              ) : (
                <li
                  key={p.page}
                  className={`page-item ${p.isCurrent ? 'active' : ''}`}
                >
                  <button
                    className='page-link'
                    onClick={() => onPageChange(p.page - 1)}
                  >
                    {p.page}
                  </button>
                </li>
              ),
            )}

            <li
              className={`page-item ${currentPage >= totalPages - 1 || totalPages === 0 ? 'disabled' : ''}`}
            >
              <button
                className='page-link'
                onClick={() => {
                  if (currentPage < totalPages - 1)
                    onPageChange(currentPage + 1)
                }}
              >
                <i className='bi bi-chevron-right'></i>
              </button>
            </li>
          </ul>
        </nav>
      </div>
    </div>
  )
}

export default Pagination
