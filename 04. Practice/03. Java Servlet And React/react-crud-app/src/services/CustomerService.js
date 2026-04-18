import axios from "axios";

const API_URL = "http://localhost:8080/api/customers";

export const listCustomer = () => axios.get(API_URL);

export const getCustomerById = (id) => axios.get(`${API_URL}?id=${id}`);

export const addCustomer = (customer) => {
    const params = new URLSearchParams();
    params.append("action", "add");
    params.append("firstName", customer.firstName);
    params.append("lastName", customer.lastName);
    params.append("birthDate", customer.birthDate);
    params.append("email", customer.email);
    params.append("phone", customer.phone);
    params.append("address", customer.address);
    params.append("description", customer.description);
    return axios.post(API_URL, params);
};

export const updateCustomer = (customer) => {
    const params = new URLSearchParams();
    params.append("action", "edit");
    params.append("id", customer.id);
    params.append("firstName", customer.firstName);
    params.append("lastName", customer.lastName);
    params.append("birthDate", customer.birthDate);
    params.append("email", customer.email);
    params.append("phone", customer.phone);
    params.append("address", customer.address);
    params.append("description", customer.description);
    return axios.post(API_URL, params);
};

export const deleteCustomer = (id) => {
    const params = new URLSearchParams();
    params.append("action", "delete");
    params.append("id", id);
    return axios.post(API_URL, params);
};

export const searchCustomers = (keyword) => axios.get(`${API_URL}?search=${keyword}`);