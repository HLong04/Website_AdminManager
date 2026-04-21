import { BrowserRouter, Routes, Route } from 'react-router-dom'
import Header from './components/Header'
import Footer from './components/Footer'
import ListCustomer from './components/customercomponent/CustomersList'
import CustomerForm from './components/customercomponent/CustomerForm'
import CustomerDetail from './components/customercomponent/CustomerDetail'
import SearchCustomer from './components/customercomponent/SearchCustomer'

function App() {
  return (
    <>
      <BrowserRouter>
        <Header />
        <Routes>
          <Route path='/' element={<SearchCustomer />} />
          <Route path='/add' element={<CustomerForm />} />
          <Route path='/edit/:id' element={<CustomerForm />} />
          <Route path='/detail/:id' element={<CustomerDetail />} />
        </Routes>
        <Footer />
      </BrowserRouter>
    </>
  )
}

export default App
