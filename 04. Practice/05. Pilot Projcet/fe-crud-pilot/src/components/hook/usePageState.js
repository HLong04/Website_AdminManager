import { useEffect, useMemo } from 'react'
import { useSearchParams } from 'react-router-dom'

const usePageState = (pageKey) => {
  const [searchParams, setSearchParams] = useSearchParams()

  // Đọc sessionStorage ngay lúc render — không cần đợi effect
  const effectiveParams = useMemo(() => {
    if (searchParams.toString() === '') {
      const saved = sessionStorage.getItem(pageKey)
      if (saved) return new URLSearchParams(saved)
    }
    return searchParams
  }, [searchParams, pageKey])

  // Cập nhật URL về đúng giá trị (chạy sau render)
  useEffect(() => {
    const saved = sessionStorage.getItem(pageKey)
    if (saved && searchParams.toString() === '') {
      setSearchParams(new URLSearchParams(saved), { replace: true })
    }
  }, [])

  // Lưu URL mỗi khi thay đổi
  useEffect(() => {
    if (searchParams.toString() !== '') {
      sessionStorage.setItem(pageKey, searchParams.toString())
    } else {
      sessionStorage.removeItem(pageKey)
    }
  }, [searchParams, pageKey])

  return [effectiveParams, setSearchParams]
}

export default usePageState
