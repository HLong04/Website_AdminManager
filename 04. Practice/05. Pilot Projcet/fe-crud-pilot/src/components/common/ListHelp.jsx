import { useEffect, useState } from 'react'
import { listBrands } from '../service/BrandService'

export const SelectListBrands = ({ onChange, value }) => {
  const [brands, setBrands] = useState([])

  useEffect(() => {
    listBrands(0, 100)
      .then((response) => {
        setBrands(response.data.content)
      })
      .catch((error) => console.log(error))
  }, [])

  return (
    <select
      className='form-select'
      name='brandId'
      id='brandName'
      value={value}
      onChange={onChange}
    >
      <option value={0}>-- Chọn thương hiệu --</option>
      {brands.map((brand) => (
        <option key={brand.brandId} value={brand.brandId}>
          {brand.brandName}
        </option>
      ))}
    </select>
  )
}
