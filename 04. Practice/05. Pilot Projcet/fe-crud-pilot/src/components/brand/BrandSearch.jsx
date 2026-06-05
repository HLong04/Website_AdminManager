import { useEffect, useState } from 'react'
import AdminLayout from '../layout/AdminLayout'
import BrandList from './BrandList'
<<<<<<< HEAD
import {
  listBrandsSortId,
  listBrandsStatus,
  searchBrands,
} from '../service/BrandService'
=======
import { listBrandsSortId, searchBrands } from '../service/BrandService'
>>>>>>> 05b3a758ec56bec24ee82d4dca47dfed220166e9
import usePageState from '../hook/usePageState'
import { useLocation, useNavigate } from 'react-router-dom'
import { toast } from 'react-toastify'

const DEFAULT_SEARCH = {
  keyword: '',
}

const BrandSearch = () => {
  const [searchParams, setSearchParams] = usePageState('brandSearch')
  const currentPage = Number(searchParams.get('page')) || 0
<<<<<<< HEAD
  const token = localStorage.getItem('token')
  const role = localStorage.getItem('role')
=======
>>>>>>> 05b3a758ec56bec24ee82d4dca47dfed220166e9
  const location = useLocation()
  const navigate = useNavigate()
  const [searchBrand, setSearchBrand] = useState(DEFAULT_SEARCH)
  const [input, setInput] = useState(DEFAULT_SEARCH)
  const [brands, setBrands] = useState([])
  const [totalPages, setTotalPages] = useState(0)
  const [totalElements, setTotalElements] = useState(0)

  // Thông báo Toast
  useEffect(() => {
    if (location.state?.message) {
      toast[location.state.type || 'success'](location.state.message)
      navigate(location.pathname, { replace: true, state: null })
    }
  }, [])

  useEffect(() => {
<<<<<<< HEAD
    let fetchApi
    if (searchBrand.keyword.trim()) {
      fetchApi = searchBrands(searchBrand.keyword, currentPage)
    } else {
      if (token && role === 'ADMIN') {
        fetchApi = listBrandsSortId(currentPage)
      } else {
        fetchApi = listBrandsStatus(currentPage)
      }
    }
=======
    const fetchApi = searchBrand.keyword.trim()
      ? searchBrands(searchBrand.keyword, currentPage)
      : listBrandsSortId(currentPage)
>>>>>>> 05b3a758ec56bec24ee82d4dca47dfed220166e9

    fetchApi
      .then((res) => {
        const content = res.data.content
        if (content.length === 0 && currentPage > 0) {
          setSearchParams({ page: currentPage - 1 })
        } else {
          setBrands(content)
          setTotalPages(res.data.page.totalPages)
          setTotalElements(res.data.page.totalElements)
        }
      })
      .catch((err) => console.error(err))
<<<<<<< HEAD
  }, [currentPage, searchBrand, token, role])
=======
  }, [currentPage, searchBrand])
>>>>>>> 05b3a758ec56bec24ee82d4dca47dfed220166e9

  // Điều kiện vô hiệu hóa nút
  const isFormEmpty = input.keyword.trim() === ''
  const isSearchDisabled = isFormEmpty

  // Xử lý Reset
  const handleReset = () => {
    setInput(DEFAULT_SEARCH)
    setSearchBrand(DEFAULT_SEARCH)
    setSearchParams({ page: 0 })
  }

  // Xử lý Tìm kiếm
  const handleSearch = () => {
    setSearchBrand({ ...input })
    setSearchParams({
      page: 0,
      keyword: input.keyword,
    })
  }

  // Xử lý chuyển trang
  const handlePageChange = (page) => {
    setSearchParams({
      page,
      keyword: searchBrand.keyword,
    })
  }

  const handleInputChange = (field, value) => {
    setInput((prev) => ({ ...prev, [field]: value }))
  }

  return (
    <AdminLayout>
      <div className='card shadow-sm border-0 mb-4'>
        <div className='card-body p-3'>
          <h5 className='mb-0 fw-bold text-dark'>Danh sách thương hiệu</h5>
          <form className='row py-3 g-3 align-items-center'>
            <div className='col-md-12'>
              <div className='input-group'>
                <span className='input-group-text bg-white border-end-0 text-muted'>
                  <i className='bi bi-search'></i>
                </span>
                <input
                  type='text'
                  value={input.keyword}
                  onChange={(e) => handleInputChange('keyword', e.target.value)}
                  className='form-control border-start-0'
                  placeholder='Tên thương hiệu...'
                />
                <button
                  type='button'
                  className={`btn btn-primary px-4 ${isSearchDisabled ? 'disabled' : ''}`}
                  onClick={handleSearch}
                >
                  Tìm kiếm
                </button>
                <button
                  type='button'
                  className='btn btn-light px-4 text-danger'
                  onClick={handleReset}
                >
                  Dọn dẹp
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
