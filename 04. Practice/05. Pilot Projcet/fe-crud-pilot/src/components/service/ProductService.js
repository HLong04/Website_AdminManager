import api from './api'

const REST_API_URL_PRODUCT = '/products'

// page destop = 5, page mobile = 7
export const listProducts = (page = 0, size = 5) =>
  api.get(`${REST_API_URL_PRODUCT}?page=${page}&size=${size}`)

export const searchProducts = (
  productName,
  brandId,
  minPrice,
  maxPrice,
  page = 0,
  size = 5,
) =>
  api.get(
    `${REST_API_URL_PRODUCT}/search?productName=${productName}&brandId=${brandId}&minPrice=${minPrice}&maxPrice=${maxPrice}&page=${page}&size=${size}`,
  )

export const getProductId = (productId) =>
  api.get(`${REST_API_URL_PRODUCT}/${productId}`)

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
