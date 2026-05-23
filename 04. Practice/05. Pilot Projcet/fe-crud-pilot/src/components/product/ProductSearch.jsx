import { useEffect, useState } from 'react'
import AdminLayout from '../layout/AdminLayout'
import ProductList from './ProductList'
import { listProducts, searchProducts } from '../service/ProductService'
import { SelectListBrands } from '../common/ListHelp'
import usePageState from '../hook/usePageState'

const ProductSearch = () => {
  const [searchParams, setSearchParams] = usePageState('productSearch') // ← bỏ isRestored

  // Đọc từ URL
  const currentPage = Number(searchParams.get('page')) || 0
  const keyword = searchParams.get('keyword') || ''
  const brandId = Number(searchParams.get('brandId')) || 0
  const minPrice = searchParams.get('minPrice') || ''
  const maxPrice = searchParams.get('maxPrice') || ''

  const [inputKeyword, setInputKeyword] = useState(keyword)
  const [inputMinPrice, setInputMinPrice] = useState(minPrice)
  const [inputMaxPrice, setInputMaxPrice] = useState(maxPrice)

  const [products, setProducts] = useState([])
  const [totalPages, setTotalPages] = useState(0)
  const [totalElements, setTotalElements] = useState(0)

  const setCommon = (response) => {
    setProducts(response.data.content)
    setTotalPages(response.data.page.totalPages)
    setTotalElements(response.data.page.totalElements)
  }

  const updateParams = (overrides) => {
    setSearchParams({
      page: currentPage,
      keyword,
      brandId,
      minPrice,
      maxPrice,
      ...overrides,
    })
  }

  const handlePageChange = (page) => {
    updateParams({ page })
  }

  const handleSearch = () => {
    updateParams({
      keyword: inputKeyword,
      minPrice: inputMinPrice,
      maxPrice: inputMaxPrice,
      page: 0,
    })
  }

  useEffect(() => {
    if (keyword || brandId || minPrice || maxPrice) {
      searchProducts(
        keyword,
        brandId || '',
        minPrice || '',
        maxPrice || '',
        currentPage,
      ).then((res) => setCommon(res))
    } else {
      listProducts(currentPage).then((res) => setCommon(res))
    }
  }, [searchParams])

  return (
    <AdminLayout>
      <div className='card shadow-sm border-0 mb-4'>
        <div className='card-body p-3'>
          <h5 className='mb-0 fw-bold text-dark'>Danh sách sản phẩm</h5>
          <form className='row py-3 g-3 align-items-center'>
            <div className='col-md-2'>
              <SelectListBrands
                value={brandId}
                onChange={(e) =>
                  updateParams({ brandId: e.target.value, page: 0 })
                }
              />
            </div>

            <div className='col-md-4'>
              <div className='input-group'>
                <span className='input-group-text bg-light small'>Giá từ</span>
                <input
                  type='number'
                  className='form-control'
                  value={inputMinPrice}
                  onChange={(e) => setInputMinPrice(e.target.value)}
                  placeholder='Min $'
                />
                <span className='input-group-text bg-light small'>đến</span>
                <input
                  type='number'
                  className='form-control'
                  value={inputMaxPrice}
                  onChange={(e) => setInputMaxPrice(e.target.value)}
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
                  value={inputKeyword}
                  onChange={(e) => setInputKeyword(e.target.value)}
                  className='form-control border-start-0'
                  placeholder='Tên sản phẩm...'
                />
                {Number(inputMinPrice) > Number(inputMaxPrice) &&
                inputMaxPrice !== '' ? (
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
