import { useEffect, useState } from 'react'
import AdminLayout from '../layout/AdminLayout'
import ProductList from './ProductList'
import { searchProducts } from '../service/ProductService'
import { SelectListBrands } from '../common/ListHelp'
import usePageState from '../hook/usePageState'
import { useLocation } from 'react-router-dom'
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
  const location = useLocation()

  const [searchProduct, setSearchProduct] = useState(DEFAULT_SEARCH)
  const [input, setInput] = useState(DEFAULT_SEARCH)

  const [products, setProducts] = useState([])
  const [totalPages, setTotalPages] = useState(0)
  const [totalElements, setTotalElements] = useState(0)

  useEffect(() => {
    //nếu resetPage = true thì xoá search param page và session để quay về trang 0
    if (location.state?.resetPage) {
      setSearchParams({ page: 0 })
      sessionStorage.removeItem('productSearch')
    }
    // nếu message tồn tại thì hiển thị thông báo
    if (location.state?.message) {
      toast[location.state.type || 'success'](location.state.message)
    }
  }, [])

  useEffect(() => {
    searchProducts(searchProduct, currentPage)
      .then((res) => {
        setProducts(res.data.content)
        setTotalPages(res.data.page.totalPages)
        setTotalElements(res.data.page.totalElements)
      })
      .catch((err) => console.error(err))
  }, [currentPage, searchProduct])

  //update search param and trigger useEffect to search product
  const handleSearch = () => {
    setSearchProduct({ ...input })
    setSearchParams({ page: 0 })
  }

  const handlePageChange = (page) => {
    setSearchParams({ page })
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
                {Number(input.minPrice) > Number(input.maxPrice) &&
                input.maxPrice !== '' ? (
                  <span className='input-group-text text-danger bg-danger-subtle small'>
                    Giá min &gt; max!
                  </span>
                ) : (
                  <button
                    type='button'
                    className='btn btn-primary px-4'
                    onClick={handleSearch}
                  >
                    Tìm kiếm
                  </button>
                )}
              </div>
            </div>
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
