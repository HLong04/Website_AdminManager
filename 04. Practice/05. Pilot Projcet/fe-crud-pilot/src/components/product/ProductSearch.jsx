import { useEffect, useState } from 'react'
import AdminLayout from '../layout/AdminLayout'
import ProductList from './ProductList'
<<<<<<< HEAD
import {
  listProducts,
  listProductsIsActive,
  searchProducts,
} from '../service/ProductService'
=======
import { searchProducts } from '../service/ProductService'
>>>>>>> 05b3a758ec56bec24ee82d4dca47dfed220166e9
import { SelectListBrands } from '../common/ListHelp'
import usePageState from '../hook/usePageState'
import { useLocation, useNavigate } from 'react-router-dom'
import { toast } from 'react-toastify'

const DEFAULT_SEARCH = {
  productName: '',
  brandId: 0,
  minPrice: '',
  maxPrice: '',
}

const ProductSearch = () => {
  const [searchParams, setSearchParams] = usePageState('productSearch')
  const currentPage = Number(searchParams.get('page')) || 0
<<<<<<< HEAD
  const token = localStorage.getItem('token')
  const role = localStorage.getItem('role')
=======
>>>>>>> 05b3a758ec56bec24ee82d4dca47dfed220166e9
  const location = useLocation()
  const navigate = useNavigate()
  const [searchProduct, setSearchProduct] = useState(DEFAULT_SEARCH)
  const [input, setInput] = useState(DEFAULT_SEARCH)
  const [products, setProducts] = useState([])
  const [totalPages, setTotalPages] = useState(0)
  const [totalElements, setTotalElements] = useState(0)

  // Lùi về trang trước khi xoá hết trang đó
  useEffect(() => {
    if (location.state?.message) {
      toast[location.state.type || 'success'](location.state.message)
      navigate(location.pathname, { replace: true, state: null })
    }
  }, [])

  useEffect(() => {
<<<<<<< HEAD
    let fetchApi

    if (searchProduct.keyword && searchProduct.keyword.trim() !== '') {
      fetchApi = searchProducts(searchProduct, currentPage)
    } else {
      if (token && role === 'ADMIN') {
        fetchApi = listProducts(currentPage)
      } else {
        fetchApi = listProductsIsActive(currentPage)
      }
    }

    fetchApi
=======
    searchProducts(searchProduct, currentPage)
>>>>>>> 05b3a758ec56bec24ee82d4dca47dfed220166e9
      .then((res) => {
        const content = res.data.content
        if (content.length === 0 && currentPage > 0) {
          setSearchParams({ page: currentPage - 1 })
        } else {
          setProducts(content)
          setTotalPages(res.data.page.totalPages)
          setTotalElements(res.data.page.totalElements)
        }
      })
      .catch((err) => console.error(err))
<<<<<<< HEAD
  }, [currentPage, searchProduct, token, role])
=======
  }, [currentPage, searchProduct])
>>>>>>> 05b3a758ec56bec24ee82d4dca47dfed220166e9

  const isFormEmpty =
    input.productName.trim() === '' &&
    input.brandId === 0 &&
    input.minPrice === '' &&
    input.maxPrice === ''

  const isPriceError =
    input.minPrice !== '' &&
    input.maxPrice !== '' &&
    Number(input.minPrice) > Number(input.maxPrice)

  const isSearchDisabled = isFormEmpty || isPriceError

  const handleReset = () => {
    setInput(DEFAULT_SEARCH)
    setSearchProduct(DEFAULT_SEARCH)
    setSearchParams({ page: 0 })
  }

  //update search param and trigger useEffect to search product
  const handleSearch = () => {
    setSearchProduct({ ...input })
    setSearchParams({
      page: 0,
      productName: input.productName,
      brandId: input.brandId,
      minPrice: input.minPrice,
      maxPrice: input.maxPrice,
    })
  }

  const handlePageChange = (page) => {
    setSearchParams({
      page,
      productName: searchProduct.productName,
      brandId: searchProduct.brandId,
      minPrice: searchProduct.minPrice,
      maxPrice: searchProduct.maxPrice,
    })
  }
  const handleInputChange = (field, value) => {
    setInput((prev) => ({ ...prev, [field]: value }))
  }

  return (
    <AdminLayout>
      <div className='card shadow-sm border-0 mb-4'>
        <div className='card-body p-3'>
          <h5 className='mb-0 fw-bold text-dark'>Danh sách sản phẩm</h5>
          <form className='row py-3 g-3 align-items-center'>
            <div className='col-md-2'>
              <SelectListBrands
                value={input.brandId}
                onChange={(e) =>
                  handleInputChange('brandId', parseInt(e.target.value) || 0)
                }
              />
            </div>

            <div className='col-md-4'>
              <div className='input-group'>
                <span className='input-group-text bg-light small'>Giá từ</span>
                <input
                  type='number'
                  min='0'
                  className='form-control'
                  value={input.minPrice}
                  onChange={(e) =>
                    handleInputChange('minPrice', e.target.value)
                  }
                  placeholder='Min $'
                />
                <span className='input-group-text bg-light small'>đến</span>
                <input
                  type='number'
                  min='0'
                  className='form-control'
                  value={input.maxPrice}
                  onChange={(e) =>
                    handleInputChange('maxPrice', e.target.value)
                  }
                  placeholder='Max $'
                />
              </div>
            </div>

            <div className='col-md-6'>
              <div className='input-group'>
                <span className='input-group-text bg-white border-end-0 text-muted'>
                  <i className='bi bi-search'></i>
                </span>
                <input
                  type='text'
                  value={input.productName}
                  onChange={(e) =>
                    handleInputChange('productName', e.target.value)
                  }
                  className='form-control border-start-0'
                  placeholder='Tên sản phẩm...'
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
            {isPriceError && (
              <div className='text-danger small mt-1'>
                Giá tối thiểu {Number(input.minPrice).toLocaleString()} không
                được lớn hơn giá tối đa{' '}
                {Number(input.maxPrice).toLocaleString()}
              </div>
            )}
          </form>
        </div>
      </div>

      <ProductList
        products={products}
        currentPage={currentPage}
        totalPages={totalPages}
        totalElements={totalElements}
        onPageChange={handlePageChange}
      />
    </AdminLayout>
  )
}

export default ProductSearch
