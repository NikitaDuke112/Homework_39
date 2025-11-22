package com.duke.dao;

import com.duke.entity.Customer;
import org.springframework.jdbc.core.JdbcOperations;
import org.springframework.jdbc.core.ResultSetExtractor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Objects;
import java.util.Optional;

@Repository
public class CustomerDaoImpl implements CustomerDao {
    private final JdbcOperations jdbcOperations;
    private final ResultSetExtractor<Customer> customerResultSetExtractor;

    public CustomerDaoImpl(JdbcOperations jdbcOperations, ResultSetExtractor<Customer> customerResultSetExtractor) {
        this.jdbcOperations = jdbcOperations;
        this.customerResultSetExtractor = customerResultSetExtractor;
    }

    @Override
    public void create(Customer customer) {
        Objects.requireNonNull(customer, "Customer must not be null");
        int rowsInserted = this.jdbcOperations.update("INSERT INTO customer(fullName, email, socialSecurityNumber) VALUES (?, ?, ?)", customer.getFullName(), customer.getEmail(), customer.getSocialSecurityNumber());
        if (rowsInserted <= 0) {
            throw new RuntimeException("Unable to insert customer");
        }
    }

    @Override
    public List<Customer> findAll() {
        return this.jdbcOperations.query(
                "SELECT * FROM customer",
                (rs, rowNum) -> {
                    Customer c = new Customer();
                    c.setId(rs.getLong("id"));
                    c.setFullName(rs.getString("fullName"));
                    c.setEmail(rs.getString("email"));
                    c.setSocialSecurityNumber(rs.getString("socialSecurityNumber"));
                    return c;
                }
        );
    }

    @Override
    public Optional<Customer> findById(Long id) {
        Objects.requireNonNull(id, "Customer id must not be null");
        Customer customer = this.jdbcOperations.query("SELECT * FROM customer WHERE id = ?", customerResultSetExtractor, id);
        return Optional.ofNullable(customer);
    }

    @Override
    public void update(Customer customer) {
        if (customer == null || !customer.hasId()) {
            throw new IllegalArgumentException("Customer id must not be null");
        }

        int rowsUpdate = this.jdbcOperations.update("UPDATE customer SET fullName = ?, email = ?, socialSecurityNumber = ?",  customer.getFullName(), customer.getEmail(), customer.getSocialSecurityNumber());
        if (rowsUpdate <= 0) {
            throw new RuntimeException("Unable to update customer");
        }
    }

    @Override
    public void delete(Long id) {
        Objects.requireNonNull(id, "Customer id must not be null");
        int rowsDeleted = this.jdbcOperations.update("DELETE FROM customer WHERE id = ?", id);
        if (rowsDeleted <= 0) {
            throw new RuntimeException("Unable to delete customer");
        }
    }

    @Override
    public void execute(String ddlSql) {
        Objects.requireNonNull(ddlSql, "Customer ddlSql must not be null");
        this.jdbcOperations.execute(ddlSql);
    }
}
