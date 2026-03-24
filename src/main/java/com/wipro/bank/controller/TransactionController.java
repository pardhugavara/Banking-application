package com.wipro.bank.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.wipro.bank.entity.Transaction;
import com.wipro.bank.service.BankStatement;

@RestController
@RequestMapping("/tran")
public class TransactionController {
@Autowired
private BankStatement bankStatement;
@GetMapping
public List<Transaction> generatebankstatement(@RequestParam String accountNumber,@RequestParam String startDate,
		@RequestParam String endDate){
	return bankStatement.generateStatement(accountNumber, startDate, endDate);
}
}
