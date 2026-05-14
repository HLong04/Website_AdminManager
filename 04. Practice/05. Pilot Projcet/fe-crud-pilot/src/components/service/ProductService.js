import axios from 'axios'

const REST_API_URL_PRODUCT = 'http://localhost:8080/api/products'

export const listProducts = (page = 0, size = 10) =>
  axios.get(`${REST_API_URL_PRODUCT}?page=${page}&size=${size}`)

export const searchProducts = (
  productName,
  brandId,
  minPrice,
  maxPrice,
  page = 0,
  size = 10,
) =>
  axios.get(
    `${REST_API_URL_PRODUCT}/search?productName=${productName}&brandId=${brandId}&minPrice=${minPrice}&maxPrice=${maxPrice}&page=${page}&size=${size}`,
  )

export const getProductId = (productId) =>
  axios.get(`${REST_API_URL_PRODUCT}/${productId}`)

export const createProduct = (product) =>
  axios.post(REST_API_URL_PRODUCT, product)

export const updateProduct = (productId, product) =>
  axios.put(`${REST_API_URL_PRODUCT}/${productId}`, product)

export const deleteProduct = (productId) =>
  axios.delete(`${REST_API_URL_PRODUCT}/${productId}`)

export const uploadPhoto = (file) => {
  const formData = new FormData()
  formData.append('file', file)
  return axios.post(`${REST_API_URL_PRODUCT}/upload`, formData, {
    headers: { 'Content-Type': 'multipart/form-data' },
  })
}
