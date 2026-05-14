import { useEffect, useState } from 'react'
import AdminLayout from '../layout/AdminLayout'
import ProductList from './ProductList'
import { listProducts, searchProducts } from '../service/ProductService'
import { SelectListBrands } from '../common/ListHelp'

const ProductSearch = () => {
  const [keyword, setKeyword] = useState('')
  const [brandId, setBrandId] = useState(0)
  const [minPrice, setMinPrice] = useState('')
  const [maxPrice, setMaxPrice] = useState('')
  const [products, setProducts] = useState([])
  const [currentPage, setCurrentPage] = useState(0)
  const [totalPages, setTotalPages] = useState(0)
  const [totalElements, setTotalElements] = useState(0)

  const handleSearch = () => {
    setCurrentPage(0)
    if (
      keyword.trim() !== '' ||
      brandId !== 0 ||
      minPrice !== '' ||
      maxPrice !== ''
    ) {
      searchProducts(keyword, brandId || '', minPrice || '', maxPrice || '')
        .then((response) => {
          setProducts(response.data.content)
          setTotalPages(response.data.page.totalPages)
          setTotalElements(response.data.page.totalElements)
        })
        .catch((error) => console.log(error))
    } else {
      listProducts(0)
        .then((response) => {
          setProducts(response.data.content)
          setTotalPages(response.data.page.totalPages)
          setTotalElements(response.data.age.totalElements)
        })
        .catch((error) => console.log(error))
    }
  }
  useEffect(() => {
    listProducts(currentPage)
      .then((response) => {
        setProducts(response.data.content)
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
            <div className='col-md-2'>
              <SelectListBrands
                value={brandId}
                onChange={(e) => setBrandId(parseInt(e.target.value))}
              />
            </div>

            <div className='col-md-4'>
              <div className='input-group'>
                <span className='input-group-text bg-light small'>Giá từ</span>
                <input
                  type='number'
                  className='form-control'
                  value={minPrice}
                  onChange={(e) => setMinPrice(e.target.value)}
                  placeholder='Min $'
                />
                <span className='input-group-text bg-light small'>đến</span>
                <input
                  type='number'
                  className='form-control'
                  value={maxPrice}
                  onChange={(e) => setMaxPrice(e.target.value)}
                  placeholder='Max $'
                />
              </div>
            </div>

            <div className='col-md-4'>
              <div className='input-group'>
                <span className='input-group-text bg-white border-end-0 text-muted'>
                  <i className='bi bi-search'></i>
                </span>
                <input
                  type='text'
                  value={keyword}
                  onChange={(e) => setKeyword(e.target.value)}
                  className='form-control border-start-0'
                  placeholder='Tên sản phẩm...'
                />
              </div>
            </div>

            <div className='col-md-2'>
              <button
                type='button'
                className='btn btn-primary px-4'
                onClick={handleSearch}
              >
                Tìm kiếm
              </button>
            </div>
          </form>
        </div>
      </div>
      <ProductList
        products={products}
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

export default ProductSearch
