package com.logic.ems_Backend.customer;


import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface CustomerRepository extends JpaRepository<Customer,Integer> {
    public Long countById(Integer id);


    @Query("SELECT c FROM Customer c " +
            "WHERE (:filter IS NULL OR LOWER(c.firstName) LIKE LOWER(CONCAT('%', :filter, '%')) " +
            "      OR LOWER(c.lastName) LIKE LOWER(CONCAT('%', :filter, '%')) " +
            "      OR c.contactNumber LIKE CONCAT('%', :filter, '%')) " +
            "AND (:firstName IS NULL OR LOWER(c.firstName) LIKE LOWER(CONCAT('%', :firstName, '%'))) " +
            "AND (:lastName IS NULL OR LOWER(c.lastName) LIKE LOWER(CONCAT('%', :lastName, '%'))) " +
            "AND (:age IS NULL OR c.age = :age) " +
            "AND (:contactNumber IS NULL OR c.contactNumber LIKE CONCAT('%', :contactNumber, '%'))")
    Page<Customer> searchCustomers(
            @Param("filter") String filter,
            @Param("firstName") String firstName,
            @Param("lastName") String lastName,
            @Param("age") Integer age,
            @Param("contactNumber") String contactNumber,
            Pageable pageable);
}