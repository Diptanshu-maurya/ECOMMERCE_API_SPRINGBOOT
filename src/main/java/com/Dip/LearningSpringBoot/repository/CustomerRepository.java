package com.Dip.LearningSpringBoot.repository;

import com.Dip.LearningSpringBoot.entity.Customer;
import com.Dip.LearningSpringBoot.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface CustomerRepository extends JpaRepository<Customer,Long> {

     Optional<Customer> findByUser(User user);
}
