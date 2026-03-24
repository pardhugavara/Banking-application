package com.wipro.bank.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.wipro.bank.entity.Transaction;

public interface TransactionRepo extends JpaRepository<Transaction, Long> {

}
