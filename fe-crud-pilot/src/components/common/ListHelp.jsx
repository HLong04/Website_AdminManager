import { useEffect, useState } from 'react'
import Select from 'react-select' // Import thư viện
import { listBrands } from '../service/BrandService'

export const SelectListBrands = ({ onChange, value }) => {
  const [options, setOptions] = useState([])

  useEffect(() => {
    listBrands(0, 100)
      .then((response) => {
        // Biến đổi dữ liệu Backend thành định dạng { value, label } của React-Select
        const brandOptions = response.data.content.map((brand) => ({
          value: brand.brandId,
          label: brand.brandName,
        }))
        setOptions(brandOptions)
      })
      .catch((error) => console.log(error))
  }, [])

  const selectedOption = options.find((opt) => opt.value === value) || null

  return (
    <Select
      className='react-select-container'
      classNamePrefix='react-select'
      options={options}
      value={selectedOption}
      isSearchable={true}
      isClearable={true}
      placeholder='Select...'
      onChange={(selected) => {
        onChange(selected ? selected.value : 0)
      }}
    />
  )
}
