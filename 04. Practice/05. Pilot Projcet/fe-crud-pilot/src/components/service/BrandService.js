import api from './api'
const REST_API_URL_BRAND = '/brands'

export const listBrands = (page = 0, size = 5) =>
  api.get(`${REST_API_URL_BRAND}?page=${page}&size=${size}`)

export const listBrandsSortId = (page = 0, size = 5) =>
  api.get(`${REST_API_URL_BRAND}/sort?page=${page}&size=${size}`)

<<<<<<< HEAD
export const listBrandsStatus = (page = 0, size = 5) =>
  api.get(`${REST_API_URL_BRAND}/status?page=${page}&size=${size}`)

=======
>>>>>>> 05b3a758ec56bec24ee82d4dca47dfed220166e9
export const searchBrands = (brandName, page = 0, size = 5) =>
  api.get(
    `${REST_API_URL_BRAND}/search?brandName=${brandName}&page=${page}&size=${size}`,
  )

export const getBrandId = (brandId) =>
  api.get(`${REST_API_URL_BRAND}/${brandId}`)

export const createBrand = (brand) => api.post(REST_API_URL_BRAND, brand)

export const updateBrand = (brandId, brand) =>
  api.put(`${REST_API_URL_BRAND}/${brandId}`, brand)

export const deleteBrand = (brandId) =>
  api.delete(`${REST_API_URL_BRAND}/${brandId}`)

export const uploadLogo = (file) => {
  const formData = new FormData()
  formData.append('file', file)
  return api.post(`${REST_API_URL_BRAND}/upload`, formData, {
    headers: { 'Content-Type': 'multipart/form-data' },
  })
}
