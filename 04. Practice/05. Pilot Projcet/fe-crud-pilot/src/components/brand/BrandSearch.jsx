import AdminLayout from '../layout/AdminLayout'
import BrandList from './BrandList'
import { useEffect, useState } from 'react'
import { listBrandsSortId, searchBrands } from '../service/BrandService'
import usePageState from '../hook/usePageState'
import { useLocation } from 'react-router-dom'
import { toast } from 'react-toastify'

const BrandSearch = () => {
  const [searchParams, setSearchParams] = usePageState('brandSearch')
  const currentPage = Number(searchParams.get('page')) || 0
  const location = useLocation()

  const [keyword, setKeyword] = useState('')
  const [brands, setBrands] = useState([])
  const [totalPages, setTotalPages] = useState(0)
  const [totalElements, setTotalElements] = useState(0)

  const setCommon = (response) => {
    setBrands(response.data.content)
    setTotalPages(response.data.page.totalPages)
    setTotalElements(response.data.page.totalElements)
  }

  useEffect(() => {
    console.log('location.state:', location.state) // ← thêm dòng này

    if (location.state?.resetPage) {
      setSearchParams({ page: 0 })
      sessionStorage.removeItem('brandSearch')
    }
    if (location.state?.message) {
      toast[location.state.type || 'success'](location.state.message)
      window.history.replaceState({}, '') // ← thêm dòng này
    }
  }, [])

  const handlePageChange = (page) => {
    setSearchParams((prev) => {
      prev.set('page', page)
      return prev
    })
  }

  const handleSearch = () => {
    handlePageChange(0)
    if (keyword.trim()) {
      searchBrands(keyword)
        .then((response) => {
          setCommon(response)
        })
        .catch((error) => console.log(error))
    } else {
      listBrandsSortId(0)
        .then((response) => {
          setCommon(response)
        })
        .catch((error) => console.log(error))
    }
  }

  useEffect(() => {
    listBrandsSortId(currentPage).then((res) => setCommon(res))
  }, [currentPage])

  return (
    <AdminLayout>
      <div className='card shadow-sm border-0 mb-4'>
        <div className='card-body p-3'>
          <h5 className='mb-0 fw-bold text-dark'>Danh sách thương hiệu</h5>
          <form className='row py-3 g-3 align-items-center'>
            <div className='col-12'>
              <div className='input-group'>
                <span className='input-group-text bg-white border-end-0 text-muted'>
                  <i className='bi bi-search'></i>
                </span>
                <input
                  type='text'
                  className='form-control border-start-0'
                  value={keyword}
                  onChange={(e) => setKeyword(e.target.value)}
                  placeholder='Tên thương hiệu...'
                />
                <button
                  type='button'
                  className='btn btn-primary px-4'
                  onClick={handleSearch}
                >
                  Tìm kiếm
                </button>
              </div>
            </div>
          </form>
        </div>
      </div>
      <BrandList
        brands={brands}
        currentPage={currentPage}
        totalPages={totalPages}
        totalElements={totalElements}
        onPageChange={handlePageChange}
      />
    </AdminLayout>
  )
}

export default BrandSearch
