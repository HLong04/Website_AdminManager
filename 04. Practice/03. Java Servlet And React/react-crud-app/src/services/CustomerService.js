import axios from 'axios'
const apiClients = axios.create({
  baseURL: 'http://localhost:8080/api/customers',
})

apiClients.interceptors.response.use(
  (response) => {
    return response.data
  },
  (error) => Promise.reject(error),
)

export const listCustomer = (pageNumber = 1) => {
  return apiClients.get('', {
    params: {
      page: pageNumber,
    },
  })
}

export const searchCustomersPage = (pageNumber = 1, keyword = '') => {
  return apiClients.get('', {
    params: {
      page: pageNumber,
      keyword: keyword !== '' ? keyword : null,
    },
  })
}

export const getCustomerById = (id) =>
  apiClients.get(``, {
    params: { id },
  })

export const addCustomer = (customer) => {
  const params = new URLSearchParams(customer)
  params.append('action', 'add')
  return apiClients.post('', params)
}

export const updateCustomer = (customer) => {
  const params = new URLSearchParams(customer)
  params.append('action', 'edit')
  return apiClients.post('', params)
}

export const deleteCustomer = (id) => {
  const params = new URLSearchParams()
  params.append('action', 'delete')
  params.append('id', id)
  return apiClients.post('', params)
}
