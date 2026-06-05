import api from './api'

const REST_API_URL_PRODUCT = '/products'

export const listProducts = (page = 0, size = 5) =>
  api.get(`${REST_API_URL_PRODUCT}?page=${page}&size=${size}`)

<<<<<<< HEAD
export const listProductsIsActive = (page = 0, size = 5) =>
  api.get(`${REST_API_URL_PRODUCT}/is-active?page=${page}&size=${size}`)

=======
>>>>>>> 05b3a758ec56bec24ee82d4dca47dfed220166e9
export const searchProducts = (searchProduct, page = 0, size = 5) => {
  const payload = {
    productName: searchProduct.productName || null,
    brandId: searchProduct.brandId || null,
    minPrice: searchProduct.minPrice ? Number(searchProduct.minPrice) : null,
    maxPrice: searchProduct.maxPrice ? Number(searchProduct.maxPrice) : null,
  }
  return api.post(
    `${REST_API_URL_PRODUCT}/search?page=${page}&size=${size}&sort=productId,desc`,
    payload,
  )
}

export const getProductId = (productId) =>
  api.get(`${REST_API_URL_PRODUCT}/${productId}`)

export const checkProductByBrandId = (brandId) =>
  api.get(`${REST_API_URL_PRODUCT}/brand/${brandId}/exists`)

export const createProduct = (product) =>
  api.post(REST_API_URL_PRODUCT, product)

export const updateProduct = (productId, product) =>
  api.put(`${REST_API_URL_PRODUCT}/${productId}`, product)

export const deleteProduct = (productId) =>
  api.delete(`${REST_API_URL_PRODUCT}/${productId}`)

export const uploadPhoto = (file) => {
  const formData = new FormData()
  formData.append('file', file)
  return api.post(`${REST_API_URL_PRODUCT}/upload`, formData, {
    headers: { 'Content-Type': 'multipart/form-data' },
  })
}
