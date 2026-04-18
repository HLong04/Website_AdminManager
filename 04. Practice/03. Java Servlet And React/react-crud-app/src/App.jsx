import { BrowserRouter, Routes, Route } from "react-router-dom";
import Header from "./component/Header";
import Footer from "./component/Footer";
import ListCustomer from "./component/ListCustomer/ListCustomer";
import CustomerForm from "./component/ListCustomer/CustomerForm";
import CustomerDetail from "./component/ListCustomer/CustomerDetail";

function App() {
    return (
        <>
            <BrowserRouter>
                <Header />
                <Routes>
                    <Route path="/" element={<ListCustomer />} />
                    <Route path="/add" element={<CustomerForm />} />
                    <Route path="/edit/:id" element={<CustomerForm />} />
                    <Route path="/detail/:id" element={<CustomerDetail />} />
                </Routes>
                <Footer />
            </BrowserRouter>
        </>
    );
}

export default App;