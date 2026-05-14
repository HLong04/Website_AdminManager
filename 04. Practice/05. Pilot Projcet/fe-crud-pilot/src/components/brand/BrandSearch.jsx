import AdminLayout from '../layout/AdminLayout'
import BrandList from './BrandList'
import { useEffect, useState } from 'react'
import { listBrands, searchBrands } from '../service/BrandService'

const BrandSearch = () => {
  const [keyword, setKeyword] = useState('')
  const [brands, setBrands] = useState([])
  const [currentPage, setCurrentPage] = useState(0)
  const [totalPages, setTotalPages] = useState(0)
  const [totalElements, setTotalElements] = useState(0)

  const handleSearch = () => {
    setCurrentPage(0)
    if (keyword.trim()) {
      searchBrands(keyword)
        .then((response) => {
          setBrands(response.data.content)
          setTotalPages(response.data.page.totalPages)
          setTotalElements(response.data.page.totalElements)
        })
        .catch((error) => console.log(error))
    } else {
      listBrands(0)
        .then((response) => {
          setBrands(response.data.content)
          setTotalPages(response.data.page.totalPages)
          setTotalElements(response.data.page.totalElements)
        })
        .catch((error) => console.log(error))
    }
  }

  useEffect(() => {
    listBrands(currentPage)
      .then((response) => {
        setBrands(response.data.content)
        setTotalPages(response.data.page.totalPages)
        setTotalElements(response.data.page.totalElements)
      })
      .catch((error) => console.log(error))
  }, [currentPage])

  return (
    <AdminLayout>
      <div className='card shadow-sm border-0 mb-4'>
        <div className='card-body p-3'>
          <form className='row g-3 align-items-center'>
            <div className='col-md-10'>
              <div className='input-group'>
                <span className='input-group-text bg-white border-end-0 text-muted'>
                  <i className='bi bi-search'></i>
                </span>
                <input
                  type='text'
                  className='form-control border-start-0'
                  value={keyword}
                  onChange={(e) => setKeyword(e.target.value)}
                  placeholder='Tìm kiếm theo tên thương hiệu...'
                />
              </div>
            </div>

            <div className='col-md-2'>
              <button
                type='button'
                className='btn btn-primary w-100'
                onClick={handleSearch}
              >
                Tìm kiếm
              </button>
            </div>
          </form>
        </div>
      </div>
      <BrandList
        brands={brands}
        currentPage={currentPage}
        totalPages={totalPages}
        totalElements={totalElements}
        onPageChange={(page) => {
          setCurrentPage(page)
        }}
      />
    </AdminLayout>
  )
}

export default BrandSearch
