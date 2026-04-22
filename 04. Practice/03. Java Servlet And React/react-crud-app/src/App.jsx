import { BrowserRouter, Routes, Route } from 'react-router-dom'
import Header from './components/Header'
import Footer from './components/Footer'
import CustomerForm from './components/customers/CustomerForm'
import CustomerDetail from './components/customers/CustomerDetail'
import SearchCustomer from './components/customers/SearchCustomer'
import './index.css'

function App() {
  return (
    <BrowserRouter>
      <div className='d-flex flex-column min-vh-100'>
        <Header />

        <main className='flex-grow-1'>
          <Routes>
            <Route path='/' element={<SearchCustomer />} />
            <Route path='/add' element={<CustomerForm />} />
            <Route path='/edit/:id' element={<CustomerForm />} />
            <Route path='/detail/:id' element={<CustomerDetail />} />
          </Routes>
        </main>

        <Footer />
      </div>
    </BrowserRouter>
  )
}

export default App
