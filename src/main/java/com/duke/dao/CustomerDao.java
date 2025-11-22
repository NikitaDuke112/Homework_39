package com.duke.dao;

import com.duke.entity.Customer;

import java.util.List;
import java.util.Optional;

public interface CustomerDao {
    void create(Customer customer);

    List<Customer> findAll();

    Optional<Customer> findById(Long id);

    void update(Customer customer);

    void delete(Long id);

    void execute(String ddlSql);
}
