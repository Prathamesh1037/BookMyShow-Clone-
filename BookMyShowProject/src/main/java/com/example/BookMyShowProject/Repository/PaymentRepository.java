package com.example.BookMyShowProject.Repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.example.BookMyShowProject.Model.Payment;
@Repository
public interface PaymentRepository extends JpaRepository <Payment,Long>{

	Optional<Payment> findByTransactionId(String transactionId);
}
