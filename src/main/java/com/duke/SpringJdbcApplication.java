package com.duke;

import com.duke.config.AppConfig;
import com.duke.dao.CustomerDao;
import com.duke.entity.Customer;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import java.util.List;
import java.util.Optional;

public class SpringJdbcApplication {
    public static void main(String[] args) {
        Customer customer1 = new Customer("Nikita Klochkov", "nikita@gmail.com", "001123");
        Customer customer2 = new Customer("Dima Kitsenko", "dima@gmail.com", "11321");

        var ctx = new AnnotationConfigApplicationContext(AppConfig.class);
        CustomerDao customerDao = ctx.getBean(CustomerDao.class);

        customerDao.execute("""
                CREATE TABLE customer (
                    id BIGINT IDENTITY(1,1) PRIMARY KEY,
                    fullName VARCHAR(255),
                    email VARCHAR(255),
                    socialSecurityNumber VARCHAR(255)
                );
                """);

        //Create
        customerDao.create(customer1);
        customerDao.create(customer2);

        //findById
        Optional<Customer> customer;
        customer = customerDao.findById(1L);
        System.out.println("Customer by id 1: " + customer);

        customer = customerDao.findById(2L);
        System.out.println("Customer by id 2: " + customer);

        // findAll
        List<Customer> customers = customerDao.findAll();
        System.out.println("List of Customers: ");
        for (Customer c : customers) {
            System.out.println(c);
        }

        // update
        customer1 = customerDao.findById(1L).orElseThrow();
        customer1.setFullName("Taras Saliy");
        customer1.setEmail("taras@gmail.com");
        customer1.setSocialSecurityNumber("556677");
        customerDao.update(customer1);

        customer1 = customerDao.findById(1L).orElseThrow();
        System.out.println("Customer by id 1: " + customer1);

        //delete
        customerDao.delete(2L);

        customers =  customerDao.findAll();
        System.out.println("List of Customers: ");
        for (Customer c : customers) {
            System.out.println(c);
        }

        customerDao.execute("DROP TABLE customer");
    }
}
