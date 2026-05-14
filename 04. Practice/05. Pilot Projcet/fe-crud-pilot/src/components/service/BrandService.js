import axios from 'axios'

const REST_API_URL_BRAND = 'http://localhost:8080/api/brands'

export const listBrands = (page = 0, size = 10) =>
  axios.get(`${REST_API_URL_BRAND}?page=${page}&size=${size}`)

export const searchBrands = (brandName, page = 0, size = 10) =>
  axios.get(
    `${REST_API_URL_BRAND}/search?brandName=${brandName}&page=${page}&size=${size}`,
  )

export const getBrandId = (brandId) =>
  axios.get(`${REST_API_URL_BRAND}/${brandId}`)

export const createBrand = (brand) => axios.post(REST_API_URL_BRAND, brand)

export const updateBrand = (brandId, brand) =>
  axios.put(`${REST_API_URL_BRAND}/${brandId}`, brand)

export const deleteBrand = (brandId) =>
  axios.delete(`${REST_API_URL_BRAND}/${brandId}`)
