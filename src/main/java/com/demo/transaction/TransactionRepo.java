package com.demo.transaction;
import java.util.*;
import org.springframework.data.jpa.repository.JpaRepository;
public interface TransactionRepo extends JpaRepository<Transaction,Long>{
Optional<Transaction> findByTransactionId(String id);
}