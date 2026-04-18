import { useEffect, useState } from 'react';
import { useNavigate, useParams } from "react-router-dom";
import { addCustomer, getCustomerById, updateCustomer } from '../../services/CustomerService';


export default function CustomerForm() {
    const { id } = useParams();
    const [customer, setCustomer] = useState({
        firstName: '', lastName: '', birthDate: '', email: '',
        phone: '', address: '', description: ''
    });
    const [error, setError] = useState({
        firstName: '', lastName: '', birthDate: '', email: '',
        phone: ''
    });

    const navigator = useNavigate();

    useEffect(() => {
        if (id) {
            getCustomerById(id).then((response) => {
                const data = response.data;
                if (data.birthDate) {
                    const date = new Date(data.birthDate);
                    const yyyy = date.getFullYear();
                    const mm = String(date.getMonth() + 1).padStart(2, '0');
                    const dd = String(date.getDate()).padStart(2, '0');
                    data.birthDate = `${yyyy}-${mm}-${dd}`;
                }
                setCustomer(data);
            }).catch((error) => {
                console.error(error);
            })
        }
    }, [id])


    const handleChange = (e) => {
        setCustomer({ ...customer, [e.target.name]: e.target.value });
    };

    const saveOrUpdateCustomer = (e) => {
        e.preventDefault();
        if (validateForm()) {
            console.log(customer);

            if (id) {
                updateCustomer(customer).then((response) => {
                    console.log(response);
                    navigator('/')
                }).catch((error) => {
                    console.error(error);
                })
            } else {
                addCustomer(customer).then((response) => {
                    console.log(response);
                    navigator('/')
                }).catch((error) => {
                    console.error(error);
                })
            }
        }
    }

    const validateForm = () => {
        let isValid = true;
        const errors = { ...error };

        if (customer.firstName.trim()) {
            errors.firstName = '';
        } else {
            errors.firstName = 'First name is required';
            isValid = false;
        }

        if (customer.lastName.trim()) {
            errors.lastName = '';
        } else {
            errors.lastName = 'Last name is required';
            isValid = false;
        }

        if (customer.birthDate.trim()) {
            errors.birthDate = '';
        } else {
            errors.birthDate = 'Birth date is required';
            isValid = false;
        }

        if (customer.email.trim()) {
            errors.email = '';
        } else {
            errors.email = 'Email is required';
            isValid = false;
        }

        if (customer.phone.trim()) {
            errors.phone = '';
        } else {
            errors.phone = 'Phone is required';
            isValid = false;
        }
        if (customer.address.trim()) {
            errors.address = '';
        } else {
            errors.address = 'Address is required';
            isValid = false;
        }

        setError(errors);
        return isValid;
    }

    const cancel = () => {
        navigator('/')
    }

    const pageTitle = () => {
        if (id) {
            return <h2 className='text-center'>Update Customer</h2>
        }
        else {
            return <h2 className='text-center'>Create Customer</h2>
        }
    }

    return (
        <section>
            <div className="container py-4">
                <div className="card shadow-2-strong" style={{ borderRadius: '15px' }}>
                    <div className="card-body p-4 p-md-5">
                        <div className="d-flex justify-content-between align-items-center mb-4">
                            {pageTitle()}
                            <button className="btn-close" onClick={cancel} />
                        </div>

                        <div className="row">
                            <div className="col-md-6 mb-4">
                                <div className="form-outline">
                                    <label className="form-label" htmlFor="firstName">First Name</label>
                                    <input type="text" name="firstName" id="firstName"
                                        className={"form-control form-control-lg " + (error.firstName ? 'is-invalid' : '')}
                                        value={customer.firstName}
                                        onChange={handleChange} />
                                    {error.firstName && <div className="invalid-feedback">{error.firstName}</div>}
                                </div>
                            </div>
                            <div className="col-md-6 mb-4">
                                <div className="form-outline">
                                    <label className="form-label" htmlFor="lastName">Last Name</label>
                                    <input type="text" name="lastName" id="lastName"
                                        className={"form-control form-control-lg " + (error.lastName ? 'is-invalid' : '')}
                                        value={customer.lastName}
                                        onChange={handleChange} />
                                    {error.lastName && <div className="invalid-feedback">{error.lastName}</div>}
                                </div>
                            </div>
                        </div>

                        <div className="row">
                            <div className="col-md-6 mb-4">
                                <div className="form-outline">
                                    <label className="form-label" htmlFor="emailAddress">Email</label>
                                    <input type="email" name="email" id="emailAddress"
                                        className={"form-control form-control-lg " + (error.email ? 'is-invalid' : '')}
                                        value={customer.email}
                                        onChange={handleChange} />
                                    {error.email && <div className="invalid-feedback">{error.email}</div>}
                                </div>
                            </div>
                            <div className="col-md-6 mb-4">
                                <div className="form-outline">
                                    <label className="form-label" htmlFor="phoneNumber">Phone Number</label>
                                    <input type="tel" name="phone" id="phoneNumber"
                                        className={"form-control form-control-lg " + (error.phone ? 'is-invalid' : '')}
                                        value={customer.phone}
                                        onChange={handleChange} />
                                    {error.phone && <div className="invalid-feedback">{error.phone}</div>}
                                </div>
                            </div>
                        </div>

                        <div className="row">
                            <div className="col-md-6 mb-4">
                                <div className="form-outline">
                                    <input type="date" name="birthDate" id="birthDate"
                                        className={"form-control form-control-lg " + (error.birthDate ? 'is-invalid' : '')}
                                        value={customer.birthDate}
                                        onChange={handleChange} />
                                    <label className="form-label" htmlFor="birthDate">Birth Date</label>
                                    {error.birthDate && <div className="invalid-feedback">{error.birthDate}</div>}
                                </div>
                            </div>
                            <div className="col-md-6 mb-4">
                                <div className="form-outline">
                                    <label className="form-label" htmlFor="address">Address</label>
                                    <input type="text" name="address" id="address"
                                        className={"form-control form-control-lg " + (error.address ? 'is-invalid' : '')}
                                        value={customer.address}
                                        onChange={handleChange} />
                                    {error.address && <div className="invalid-feedback">{error.address}</div>}
                                </div>
                            </div>
                        </div>

                        <div className="row">
                            <div className="col-md-12 mb-4">
                                <div className="form-outline">
                                    <label className="form-label" htmlFor="description">Description</label>
                                    <textarea name="description" id="description"
                                        className="form-control form-control-lg"
                                        value={customer.description}
                                        onChange={handleChange} />
                                </div>
                            </div>
                        </div>

                        <div className="mt-4 d-flex gap-2">
                            <button className="btn btn-secondary btn-lg" onClick={cancel}>
                                Cancel
                            </button>
                            <button className="btn btn-primary btn-lg" onClick={saveOrUpdateCustomer}>
                                {id ? 'Update' : 'Submit'}
                            </button>
                        </div>

                    </div>
                </div>
            </div>
        </section>
    );
}