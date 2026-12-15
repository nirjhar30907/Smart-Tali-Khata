
package service;

import java.util.ArrayList;

import model.Customer;

public class CustomerService {

    private ArrayList<Customer> customers;

    public CustomerService() {
        customers = new ArrayList<>();
    }

    public boolean addCustomer(Customer customer) {

        if (searchCustomer(customer.getCustomerId()) != null) {
            return false;
        }

        customers.add(customer);
        return true;
    }

    public ArrayList<Customer> getAllCustomers() {
        return customers;
    }

    public Customer searchCustomer(String customerId) {

        for (Customer c : customers) {

            if (c.getCustomerId().equalsIgnoreCase(customerId)) {
                return c;
            }
        }

        return null;
    }

    public boolean updateCustomer(String id, String name,
            String phone, String address) {

        Customer customer = searchCustomer(id);

        if (customer != null) {

            customer.setName(name);
            customer.setPhone(phone);
            customer.setAddress(address);

            return true;
        }

        return false;
    }

    public boolean deleteCustomer(String id) {

        Customer customer = searchCustomer(id);

        if (customer != null) {
            customers.remove(customer);
            return true;
        }

        return false;
    }
}

