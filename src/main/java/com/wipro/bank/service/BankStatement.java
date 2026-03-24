package com.wipro.bank.service;

import java.time.LocalDate;
import java.time.chrono.ChronoLocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.wipro.bank.entity.Transaction;
import com.wipro.bank.repo.TransactionRepo;

import jakarta.validation.constraints.AssertFalse.List;
import lombok.AllArgsConstructor;

@Component
@AllArgsConstructor
public class BankStatement {

	@Autowired
	private TransactionRepo transactionRepo;
	
	


	public java.util.List<Transaction>  generateStatement(String accountNumber,String startDate,String endDate){
		LocalDate start=LocalDate.parse(startDate,DateTimeFormatter.ISO_DATE);
		LocalDate end=LocalDate.parse(endDate,DateTimeFormatter.ISO_DATE);
		java.util.List<Transaction> transactionlist=transactionRepo.findAll().stream().filter(tran->tran.getAccountNumber().equals(accountNumber))
				.filter(tran->tran.getCreatedAt().isEqual(start)).filter(tran->tran.getModifiedAt().isEqual(end)).toList();
		return transactionlist;
		
	}


	
}
