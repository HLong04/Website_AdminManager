import { useState } from 'react'

const MAX_SIZE_MB = 25

export const useFileUpload = (fieldName, setError, error) => {
  const [previewImage, setPreviewImage] = useState(null)
  const [isValidFile, setIsValidFile] = useState(true)

  const handleFileChange = (e, uploadFn, onSuccess) => {
    const file = e.target.files[0]
    if (!file) return

    if (!file.type.startsWith('image/')) {
      setError({ ...error, [fieldName]: 'Đây không phải file ảnh!' })
      setIsValidFile(false)
      setPreviewImage(null)
      e.target.value = ''
      return
    }

    const sizeMB = file.size / (1024 * 1024)
    if (sizeMB > MAX_SIZE_MB) {
      setError({
        ...error,
        [fieldName]: `File quá lớn! (${sizeMB.toFixed(2)}MB) — Tối đa ${MAX_SIZE_MB}MB`,
      })
      setIsValidFile(false)
      setPreviewImage(null)
      e.target.value = ''
      return
    }

    setIsValidFile(true)
    setError({ ...error, [fieldName]: '' })
    setPreviewImage(URL.createObjectURL(file))

    uploadFn(file)
      .then((response) => onSuccess(response.data))
      .catch((error) => console.log(error))
  }

  const removeImage = (inputId, onRemove) => {
    setPreviewImage(null)
    setIsValidFile(false)
    document.getElementById(inputId).value = ''
    onRemove()
  }

  return { previewImage, isValidFile, handleFileChange, removeImage }
}
