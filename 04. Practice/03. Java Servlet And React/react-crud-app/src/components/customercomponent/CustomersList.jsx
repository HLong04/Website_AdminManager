import React, { useEffect, useState } from "react";
import { listCustomer } from "../../services/CustomerService";
import { useNavigate } from "react-router-dom";
import { deleteCustomer } from "../../services/CustomerService";
const ListCustomer = () => {
    const [customers, setCustomers] = useState([]);
    const navigator = useNavigate();

    useEffect(() => {
        getAllCustomers();
    }, [])

    const getAllCustomers = () => {
        listCustomer().then((response) => {
            setCustomers(response.data);
        }).catch((error) => {
            console.error(error);
        })
    }

    const addNewCustomer = () => {
        navigator('/add')
    }
    const editCustomer = (id) => {
        navigator(`/edit/${id}`)
    }
    const removeCustomer = (id) => {
        if (window.confirm(`Are you sure you want to delete this customer? ${id}`)) {
            deleteCustomer(id).then((response) => {
                getAllCustomers();
            }).catch((error) => {
                console.error(error);
            })
        }
    }
    const viewCustomerDetails = (id) => {
        navigator(`/detail/${id}`)
    }

    return (
        <div className="container mt-4">
            <div className="d-flex justify-content-between align-items-center mb-4 p-3 rounded shadow-sm">
                <h4 className="text-black mb-0">List Customers</h4>
                <button className="btn btn-sm btn-light text-primary fw-bold" onClick={addNewCustomer}>
                    + Add New
                </button>
            </div>

            <table className="table table-striped table-hover table-bordered">
                <thead className="table-dark">
                    <tr>
                        <th>ID</th>
                        <th>Full Name</th>
                        <th>Birth Date</th>
                        <th>Email</th>
                        <th>Phone Number</th>
                        <th>Address</th>
                        <th>Description</th>
                        <th>Actions</th>
                    </tr>
                </thead>
                <tbody>
                    {customers.length > 0 ? (
                        customers.map((item) => (
                            <tr key={item.id}>
                                <td>{item.id}</td>
                                <td>{item.firstName} {item.lastName}</td>
                                <td>{item.birthDate}</td>
                                <td>{item.email}</td>
                                <td>{item.phone}</td>
                                <td>{item.address}</td>
                                <td>{item.description}</td>
                                <td className="d-flex gap-2">
                                    <button className="btn btn-sm btn-outline-primary" onClick={() => editCustomer(item.id)}>Edit</button>
                                    <button className="btn btn-sm btn-outline-danger" onClick={() => removeCustomer(item.id)}>Delete</button>
                                    <button className="btn btn-sm btn-outline-info" onClick={() => viewCustomerDetails(item.id)}>Details</button>
                                </td>
                            </tr>
                        ))
                    ) : (
                        <tr>
                            <td colSpan="7" className="text-center text-muted py-4">
                                Loading data or no customers available...
                            </td>
                        </tr>
                    )}
                </tbody>
            </table>
        </div>
    );
}
export default ListCustomer;